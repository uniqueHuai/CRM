package com.ruoyi.crm.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.core.exception.ServiceException;
import com.ruoyi.common.core.utils.StringUtils;
import com.ruoyi.common.security.utils.SecurityUtils;
import com.ruoyi.crm.mapper.CrmMvpMapper;
import com.ruoyi.crm.support.CrmColumn;
import com.ruoyi.crm.support.CrmCriterion;
import com.ruoyi.crm.support.CrmTable;
import com.ruoyi.system.api.domain.SysUser;
import com.ruoyi.system.api.model.LoginUser;

/**
 * CRM MVP business service.
 *
 * @author ruoyi
 */
@Service
public class CrmMvpService
{
    private static final String STATUS_NEW = "NEW";
    private static final String STATUS_CONVERTED = "CONVERTED";
    private static final String STATUS_INVALID = "INVALID";
    private static final String CUSTOMER_ACTIVE = "ACTIVE";
    private static final String CUSTOMER_POOL = "POOL";
    private static final String CONTRACT_DRAFT = "DRAFT";
    private static final String CONTRACT_APPROVING = "APPROVING";
    private static final String CONTRACT_SIGNED = "SIGNED";
    private static final String RECEIVABLE_WAITING = "WAITING";
    private static final String RECEIVABLE_PARTIAL = "PARTIAL_RECEIVED";
    private static final String RECEIVABLE_RECEIVED = "RECEIVED";

    @Autowired
    private CrmMvpMapper mapper;

    public List<Map<String, Object>> list(CrmTable table, Map<String, Object> query, boolean ownerScoped)
    {
        return mapper.selectList(table.getTableName(), table.getColumns(), buildCriteria(table, query, ownerScoped));
    }

    public Map<String, Object> get(CrmTable table, Long id, boolean ownerScoped)
    {
        Map<String, Object> record = mapper.selectById(table.getTableName(), table.getColumns(), id);
        if (record == null || !canAccess(record, ownerScoped))
        {
            throw new ServiceException("数据不存在或无权访问");
        }
        return record;
    }

    public Long create(CrmTable table, Map<String, Object> body)
    {
        Map<String, Object> record = prepareInsert(table, body);
        return mapper.insert(table.getTableName(), insertColumns(table, record), record);
    }

    public int update(CrmTable table, Long id, Map<String, Object> body)
    {
        get(table, id, true);
        Map<String, Object> record = prepareUpdate(table, body);
        if (record.isEmpty())
        {
            return 0;
        }
        return mapper.update(table.getTableName(), updateColumns(table, record), record, id);
    }

    @Transactional(rollbackFor = Exception.class)
    public int assignLead(Long id, Map<String, Object> body)
    {
        get(CrmTable.LEAD, id, true);
        return mapper.update(CrmTable.LEAD.getTableName(), updateColumns(CrmTable.LEAD, bodyOfOwner(body)), bodyOfOwner(body), id);
    }

    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> convertLead(Long id, Map<String, Object> body)
    {
        Map<String, Object> lead = get(CrmTable.LEAD, id, true);
        if (STATUS_CONVERTED.equals(lead.get("status")))
        {
            throw new ServiceException("线索已转客户，不能重复转换");
        }
        Map<String, Object> customer = new HashMap<>();
        customer.put("customerName", firstNonBlank(body.get("customerName"), lead.get("companyName"), lead.get("leadName")));
        customer.put("source", firstNonBlank(body.get("source"), lead.get("source")));
        customer.put("status", CUSTOMER_ACTIVE);
        customer.put("ownerUserId", firstNonBlank(body.get("ownerUserId"), lead.get("ownerUserId"), currentUserId()));
        customer.put("deptId", firstNonBlank(body.get("deptId"), lead.get("deptId"), currentDeptId()));
        customer.put("remark", body.get("remark"));
        Long customerId = create(CrmTable.CUSTOMER, customer);

        Long contactId = null;
        Object contactName = firstNonBlank(body.get("contactName"), lead.get("contactName"));
        Object mobile = firstNonBlank(body.get("mobile"), lead.get("mobile"));
        if (StringUtils.isNotEmpty(Objects.toString(contactName, "")) || StringUtils.isNotEmpty(Objects.toString(mobile, "")))
        {
            Map<String, Object> contact = new HashMap<>();
            contact.put("customerId", customerId);
            contact.put("contactName", contactName);
            contact.put("mobile", mobile);
            contact.put("isPrimary", true);
            contactId = create(CrmTable.CONTACT, contact);
        }

        Map<String, Object> patch = new HashMap<>();
        patch.put("status", STATUS_CONVERTED);
        patch.put("convertedCustomerId", customerId);
        patch.put("updateBy", currentUsername());
        patch.put("updateTime", new Date());
        mapper.update(CrmTable.LEAD.getTableName(), updateColumns(CrmTable.LEAD, patch), patch, id);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("customerId", customerId);
        result.put("contactId", contactId);
        return result;
    }

    public int invalidLead(Long id)
    {
        Map<String, Object> data = new HashMap<>();
        data.put("status", STATUS_INVALID);
        Map<String, Object> patch = prepareUpdate(CrmTable.LEAD, data);
        return mapper.update(CrmTable.LEAD.getTableName(), updateColumns(CrmTable.LEAD, patch), patch, id);
    }

    @Transactional(rollbackFor = Exception.class)
    public int assignCustomer(Long id, Map<String, Object> body)
    {
        get(CrmTable.CUSTOMER, id, true);
        Map<String, Object> patch = bodyOfOwner(body);
        int rows = mapper.update(CrmTable.CUSTOMER.getTableName(), updateColumns(CrmTable.CUSTOMER, patch), patch, id);
        createOwnerHistory(id, patch.get("ownerUserId"), patch.get("deptId"));
        return rows;
    }

    @Transactional(rollbackFor = Exception.class)
    public int releaseCustomer(Long id, Map<String, Object> body)
    {
        Map<String, Object> customer = get(CrmTable.CUSTOMER, id, true);
        Map<String, Object> data = new HashMap<>();
        data.put("status", CUSTOMER_POOL);
        data.put("poolTime", new Date());
        data.put("ownerUserId", null);
        Map<String, Object> patch = prepareUpdate(CrmTable.CUSTOMER, data);
        int rows = mapper.update(CrmTable.CUSTOMER.getTableName(), updateColumns(CrmTable.CUSTOMER, patch), patch, id);
        createPoolRecord(id, "RELEASE", customer.get("ownerUserId"), null, body);
        return rows;
    }

    @Transactional(rollbackFor = Exception.class)
    public int claimCustomer(Long id, Map<String, Object> body)
    {
        Map<String, Object> customer = mapper.selectById(CrmTable.CUSTOMER.getTableName(), CrmTable.CUSTOMER.getColumns(), id);
        if (customer == null || !CUSTOMER_POOL.equals(customer.get("status")))
        {
            throw new ServiceException("客户不在公海，不能领取");
        }
        Map<String, Object> data = new HashMap<>();
        data.put("status", CUSTOMER_ACTIVE);
        data.put("ownerUserId", currentUserId());
        data.put("deptId", currentDeptId());
        Map<String, Object> patch = prepareUpdate(CrmTable.CUSTOMER, data);
        int rows = mapper.update(CrmTable.CUSTOMER.getTableName(), updateColumns(CrmTable.CUSTOMER, patch), patch, id);
        createPoolRecord(id, "CLAIM", customer.get("ownerUserId"), currentUserId(), body);
        createOwnerHistory(id, currentUserId(), currentDeptId());
        return rows;
    }

    @Transactional(rollbackFor = Exception.class)
    public Long createFollow(Map<String, Object> body)
    {
        Long id = create(CrmTable.FOLLOW_RECORD, body);
        Object customerId = body.get("customerId");
        if (customerId != null)
        {
            Map<String, Object> data = new HashMap<>();
            data.put("lastFollowTime", new Date());
            data.put("nextFollowTime", body.get("nextFollowTime"));
            Map<String, Object> patch = prepareUpdate(CrmTable.CUSTOMER, data);
            mapper.update(CrmTable.CUSTOMER.getTableName(), updateColumns(CrmTable.CUSTOMER, patch), patch, toLong(customerId));
        }
        return id;
    }

    @Transactional(rollbackFor = Exception.class)
    public int changeOpportunityStage(Long id, String toStage, Map<String, Object> body)
    {
        Map<String, Object> opportunity = get(CrmTable.OPPORTUNITY, id, true);
        Map<String, Object> data = new HashMap<>();
        data.put("stage", toStage);
        Map<String, Object> patch = prepareUpdate(CrmTable.OPPORTUNITY, data);
        int rows = mapper.update(CrmTable.OPPORTUNITY.getTableName(), updateColumns(CrmTable.OPPORTUNITY, patch), patch, id);
        Map<String, Object> log = new HashMap<>();
        log.put("opportunityId", id);
        log.put("fromStage", opportunity.get("stage"));
        log.put("toStage", toStage);
        log.put("operatorUserId", currentUserId());
        log.put("remark", body == null ? null : body.get("remark"));
        create(CrmTable.OPPORTUNITY_STAGE_LOG, log);
        return rows;
    }

    public int wonOpportunity(Long id, Map<String, Object> body)
    {
        return changeOpportunityStage(id, "WON", body);
    }

    public int lostOpportunity(Long id, Map<String, Object> body)
    {
        Map<String, Object> opportunity = get(CrmTable.OPPORTUNITY, id, true);
        Map<String, Object> patch = body == null ? new HashMap<>() : new HashMap<>(body);
        patch.put("stage", "LOST");
        patch = prepareUpdate(CrmTable.OPPORTUNITY, patch);
        int rows = mapper.update(CrmTable.OPPORTUNITY.getTableName(), updateColumns(CrmTable.OPPORTUNITY, patch), patch, id);
        Map<String, Object> log = new HashMap<>();
        log.put("opportunityId", id);
        log.put("fromStage", opportunity.get("stage"));
        log.put("toStage", "LOST");
        log.put("operatorUserId", currentUserId());
        log.put("remark", body == null ? null : firstNonBlank(body.get("lostReason"), body.get("remark")));
        create(CrmTable.OPPORTUNITY_STAGE_LOG, log);
        return rows;
    }

    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> publishTemplate(Long id)
    {
        Map<String, Object> template = get(CrmTable.CONTRACT_TEMPLATE, id, false);
        int versionNo = ((Number) firstNonBlank(template.get("currentVersion"), 0)).intValue() + 1;
        Map<String, Object> version = new HashMap<>();
        version.put("templateId", id);
        version.put("versionNo", versionNo);
        version.put("contentSnapshot", template.get("content"));
        version.put("variablesSnapshot", template.get("variablesJson"));
        version.put("publishBy", currentUsername());
        version.put("publishTime", new Date());
        Long versionId = create(CrmTable.CONTRACT_TEMPLATE_VERSION, version);
        Map<String, Object> data = new HashMap<>();
        data.put("currentVersion", versionNo);
        data.put("status", "ENABLED");
        data.put("publishTime", new Date());
        Map<String, Object> patch = prepareUpdate(CrmTable.CONTRACT_TEMPLATE, data);
        mapper.update(CrmTable.CONTRACT_TEMPLATE.getTableName(), updateColumns(CrmTable.CONTRACT_TEMPLATE, patch), patch, id);
        return Map.of("templateId", id, "versionId", versionId, "versionNo", versionNo);
    }

    public int setTemplateStatus(Long id, String status)
    {
        Map<String, Object> data = new HashMap<>();
        data.put("status", status);
        Map<String, Object> patch = prepareUpdate(CrmTable.CONTRACT_TEMPLATE, data);
        return mapper.update(CrmTable.CONTRACT_TEMPLATE.getTableName(), updateColumns(CrmTable.CONTRACT_TEMPLATE, patch), patch, id);
    }

    @Transactional(rollbackFor = Exception.class)
    public Long createContractFromTemplate(Map<String, Object> body)
    {
        Long templateId = toLong(body.get("templateId"));
        Map<String, Object> template = get(CrmTable.CONTRACT_TEMPLATE, templateId, false);
        if (!"ENABLED".equals(template.get("status")))
        {
            throw new ServiceException("合同模板未启用");
        }
        List<Map<String, Object>> versions = list(CrmTable.CONTRACT_TEMPLATE_VERSION, Map.of("templateId", templateId), false);
        if (versions.isEmpty())
        {
            throw new ServiceException("合同模板尚未发布版本");
        }
        Map<String, Object> latest = versions.get(0);
        Map<String, Object> contract = new HashMap<>(body);
        contract.put("templateVersionId", latest.get("id"));
        contract.put("contentSnapshot", latest.get("contentSnapshot"));
        contract.put("status", CONTRACT_DRAFT);
        return create(CrmTable.CONTRACT, contract);
    }

    public int submitContract(Long id)
    {
        ensureContractStatus(id, CONTRACT_DRAFT);
        return patchContractStatus(id, CONTRACT_APPROVING);
    }

    public int approveContract(Long id)
    {
        ensureContractStatus(id, CONTRACT_APPROVING);
        return patchContractStatus(id, "APPROVED");
    }

    public int rejectContract(Long id)
    {
        ensureContractStatus(id, CONTRACT_APPROVING);
        return patchContractStatus(id, CONTRACT_DRAFT);
    }

    public int signContract(Long id)
    {
        return patchContractStatus(id, CONTRACT_SIGNED);
    }

    public Long createReceivable(Map<String, Object> body)
    {
        Map<String, Object> contract = get(CrmTable.CONTRACT, toLong(body.get("contractId")), true);
        if (!CONTRACT_SIGNED.equals(contract.get("status")))
        {
            throw new ServiceException("未签约合同不能创建应收计划");
        }
        body.putIfAbsent("customerId", contract.get("customerId"));
        body.putIfAbsent("receivedAmount", BigDecimal.ZERO);
        body.putIfAbsent("status", RECEIVABLE_WAITING);
        return create(CrmTable.RECEIVABLE, body);
    }

    @Transactional(rollbackFor = Exception.class)
    public Long createReceipt(Map<String, Object> body)
    {
        Long receivableId = toLong(body.get("receivableId"));
        Map<String, Object> receivable = get(CrmTable.RECEIVABLE, receivableId, true);
        BigDecimal receivableAmount = decimal(receivable.get("receivableAmount"));
        BigDecimal receivedAmount = decimal(receivable.get("receivedAmount"));
        BigDecimal receiptAmount = decimal(body.get("receiptAmount"));
        BigDecimal after = receivedAmount.add(receiptAmount);
        if (after.compareTo(receivableAmount) > 0)
        {
            throw new ServiceException("回款金额不能超过应收金额");
        }
        body.putIfAbsent("customerId", receivable.get("customerId"));
        body.putIfAbsent("contractId", receivable.get("contractId"));
        Long receiptId = create(CrmTable.RECEIPT, body);
        Map<String, Object> data = new HashMap<>();
        data.put("receivedAmount", after);
        data.put("status", after.compareTo(receivableAmount) == 0 ? RECEIVABLE_RECEIVED : RECEIVABLE_PARTIAL);
        Map<String, Object> patch = prepareUpdate(CrmTable.RECEIVABLE, data);
        mapper.update(CrmTable.RECEIVABLE.getTableName(), updateColumns(CrmTable.RECEIVABLE, patch), patch, receivableId);
        return receiptId;
    }

    private List<CrmCriterion> buildCriteria(CrmTable table, Map<String, Object> query, boolean ownerScoped)
    {
        List<CrmCriterion> criteria = new ArrayList<>();
        if (query != null)
        {
            for (Map.Entry<String, Object> entry : query.entrySet())
            {
                if (entry.getValue() == null || StringUtils.isEmpty(entry.getValue().toString()) || isPageParam(entry.getKey()))
                {
                    continue;
                }
                CrmColumn column = table.column(entry.getKey());
                if (column != null)
                {
                    criteria.add(new CrmCriterion(column.getColumn(), entry.getValue(), "="));
                }
            }
        }
        Long userId = currentUserId();
        if (ownerScoped && userId != null && !SecurityUtils.isAdmin(userId) && table.hasColumn("ownerUserId"))
        {
            criteria.add(new CrmCriterion(table.column("ownerUserId").getColumn(), userId, "="));
        }
        return criteria;
    }

    private boolean canAccess(Map<String, Object> record, boolean ownerScoped)
    {
        Long userId = currentUserId();
        if (!ownerScoped || userId == null || SecurityUtils.isAdmin(userId) || !record.containsKey("ownerUserId"))
        {
            return true;
        }
        return Objects.equals(toLong(record.get("ownerUserId")), userId);
    }

    private Map<String, Object> prepareInsert(CrmTable table, Map<String, Object> body)
    {
        Map<String, Object> record = sanitize(table, body);
        record.remove("id");
        record.putIfAbsent("createBy", currentUsername());
        record.putIfAbsent("createTime", new Date());
        if (table.hasColumn("ownerUserId"))
        {
            record.putIfAbsent("ownerUserId", currentUserId());
        }
        if (table.hasColumn("deptId"))
        {
            record.putIfAbsent("deptId", currentDeptId());
        }
        applyDefaults(table, record);
        return record;
    }

    private Map<String, Object> prepareUpdate(CrmTable table, Map<String, Object> body)
    {
        Map<String, Object> record = sanitize(table, body);
        record.remove("id");
        if (table.hasColumn("updateBy"))
        {
            record.put("updateBy", currentUsername());
        }
        if (table.hasColumn("updateTime"))
        {
            record.put("updateTime", new Date());
        }
        return record;
    }

    private Map<String, Object> sanitize(CrmTable table, Map<String, Object> body)
    {
        Map<String, Object> record = new HashMap<>();
        if (body == null)
        {
            return record;
        }
        for (Map.Entry<String, Object> entry : body.entrySet())
        {
            if (table.hasColumn(entry.getKey()))
            {
                record.put(entry.getKey(), entry.getValue());
            }
        }
        return record;
    }

    private void applyDefaults(CrmTable table, Map<String, Object> record)
    {
        if (table == CrmTable.LEAD)
        {
            record.putIfAbsent("status", STATUS_NEW);
        }
        else if (table == CrmTable.CUSTOMER)
        {
            record.putIfAbsent("status", "POTENTIAL");
        }
        else if (table == CrmTable.OPPORTUNITY)
        {
            record.putIfAbsent("stage", "INITIAL_CONTACT");
            record.putIfAbsent("winRate", 10);
        }
        else if (table == CrmTable.CONTRACT_TEMPLATE)
        {
            record.putIfAbsent("status", "DRAFT");
            record.putIfAbsent("currentVersion", 0);
        }
        else if (table == CrmTable.CONTRACT)
        {
            record.putIfAbsent("status", CONTRACT_DRAFT);
        }
        else if (table == CrmTable.RECEIVABLE)
        {
            record.putIfAbsent("status", RECEIVABLE_WAITING);
            record.putIfAbsent("receivedAmount", BigDecimal.ZERO);
        }
    }

    private List<CrmColumn> insertColumns(CrmTable table, Map<String, Object> record)
    {
        return table.getColumns().stream().filter(c -> !"id".equals(c.getProperty()) && record.containsKey(c.getProperty())).toList();
    }

    private List<CrmColumn> updateColumns(CrmTable table, Map<String, Object> record)
    {
        return table.getColumns().stream().filter(c -> !"id".equals(c.getProperty()) && record.containsKey(c.getProperty())).toList();
    }

    private Map<String, Object> bodyOfOwner(Map<String, Object> body)
    {
        Map<String, Object> patch = new HashMap<>();
        patch.put("ownerUserId", firstNonBlank(body.get("ownerUserId"), currentUserId()));
        patch.put("deptId", firstNonBlank(body.get("deptId"), currentDeptId()));
        patch.put("updateBy", currentUsername());
        patch.put("updateTime", new Date());
        return patch;
    }

    private void createPoolRecord(Long customerId, String action, Object fromOwner, Object toOwner, Map<String, Object> body)
    {
        Map<String, Object> record = new HashMap<>();
        record.put("customerId", customerId);
        record.put("actionType", action);
        record.put("fromOwnerUserId", fromOwner);
        record.put("toOwnerUserId", toOwner);
        record.put("operatorUserId", currentUserId());
        record.put("remark", body == null ? null : body.get("remark"));
        create(CrmTable.POOL_RECORD, record);
    }

    private void createOwnerHistory(Long customerId, Object ownerUserId, Object deptId)
    {
        Map<String, Object> owner = new HashMap<>();
        owner.put("customerId", customerId);
        owner.put("ownerUserId", ownerUserId);
        owner.put("deptId", deptId);
        owner.put("ownerType", "OWNER");
        owner.put("startTime", new Date());
        owner.put("status", "ACTIVE");
        create(CrmTable.CUSTOMER_OWNER, owner);
    }

    private void ensureContractStatus(Long id, String status)
    {
        Map<String, Object> contract = get(CrmTable.CONTRACT, id, true);
        if (!status.equals(contract.get("status")))
        {
            throw new ServiceException("合同当前状态不允许该操作");
        }
    }

    private int patchContractStatus(Long id, String status)
    {
        Map<String, Object> data = new HashMap<>();
        data.put("status", status);
        Map<String, Object> patch = prepareUpdate(CrmTable.CONTRACT, data);
        return mapper.update(CrmTable.CONTRACT.getTableName(), updateColumns(CrmTable.CONTRACT, patch), patch, id);
    }

    private boolean isPageParam(String key)
    {
        return "pageNum".equals(key) || "pageSize".equals(key) || "orderByColumn".equals(key) || "isAsc".equals(key);
    }

    private Object firstNonBlank(Object... values)
    {
        for (Object value : values)
        {
            if (value != null && StringUtils.isNotEmpty(value.toString()))
            {
                return value;
            }
        }
        return null;
    }

    private Long currentUserId()
    {
        try
        {
            return SecurityUtils.getUserId();
        }
        catch (Exception e)
        {
            return null;
        }
    }

    private Long currentDeptId()
    {
        try
        {
            LoginUser loginUser = SecurityUtils.getLoginUser();
            SysUser user = loginUser == null ? null : loginUser.getSysUser();
            return user == null ? null : user.getDeptId();
        }
        catch (Exception e)
        {
            return null;
        }
    }

    private String currentUsername()
    {
        try
        {
            String username = SecurityUtils.getUsername();
            return StringUtils.isEmpty(username) ? "system" : username;
        }
        catch (Exception e)
        {
            return "system";
        }
    }

    private Long toLong(Object value)
    {
        if (value == null)
        {
            return null;
        }
        if (value instanceof Number number)
        {
            return number.longValue();
        }
        return Long.valueOf(value.toString());
    }

    private BigDecimal decimal(Object value)
    {
        if (value == null)
        {
            return BigDecimal.ZERO;
        }
        if (value instanceof BigDecimal decimal)
        {
            return decimal;
        }
        return new BigDecimal(value.toString());
    }
}
