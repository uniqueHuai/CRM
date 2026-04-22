package com.ruoyi.crm.support;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * CRM MVP table whitelist.
 *
 * @author ruoyi
 */
public enum CrmTable
{
    LEAD("crm_lead",
            c("id"), c("leadName", "lead_name"), c("companyName", "company_name"), c("contactName", "contact_name"),
            c("mobile"), c("source"), c("status"), c("ownerUserId", "owner_user_id"), c("deptId", "dept_id"),
            c("convertedCustomerId", "converted_customer_id"), c("remark"), c("createBy", "create_by"),
            c("createTime", "create_time"), c("updateBy", "update_by"), c("updateTime", "update_time")),
    CUSTOMER("crm_customer",
            c("id"), c("customerName", "customer_name"), c("customerType", "customer_type"), c("industry"),
            c("region"), c("source"), c("level"), c("status"), c("ownerUserId", "owner_user_id"),
            c("deptId", "dept_id"), c("lastFollowTime", "last_follow_time"), c("nextFollowTime", "next_follow_time"),
            c("poolTime", "pool_time"), c("remark"), c("createBy", "create_by"), c("createTime", "create_time"),
            c("updateBy", "update_by"), c("updateTime", "update_time")),
    CONTACT("crm_contact",
            c("id"), c("customerId", "customer_id"), c("contactName", "contact_name"), c("mobile"), c("position"),
            c("department"), c("decisionRole", "decision_role"), c("wechat"), c("email"), c("isPrimary", "is_primary"),
            c("remark"), c("createBy", "create_by"), c("createTime", "create_time"), c("updateBy", "update_by"),
            c("updateTime", "update_time")),
    FOLLOW_RECORD("crm_follow_record",
            c("id"), c("targetType", "target_type"), c("targetId", "target_id"), c("leadId", "lead_id"),
            c("customerId", "customer_id"), c("contactId", "contact_id"), c("opportunityId", "opportunity_id"),
            c("contractId", "contract_id"), c("followType", "follow_type"), c("content"), c("customerDemand", "customer_demand"),
            c("customerObjection", "customer_objection"), c("nextAction", "next_action"), c("nextFollowTime", "next_follow_time"),
            c("attachmentIds", "attachment_ids"), c("ownerUserId", "owner_user_id"), c("createBy", "create_by"),
            c("createTime", "create_time"), c("updateBy", "update_by"), c("updateTime", "update_time")),
    POOL_RECORD("crm_pool_record",
            c("id"), c("customerId", "customer_id"), c("actionType", "action_type"), c("fromOwnerUserId", "from_owner_user_id"),
            c("toOwnerUserId", "to_owner_user_id"), c("operatorUserId", "operator_user_id"), c("remark"),
            c("createBy", "create_by"), c("createTime", "create_time")),
    CUSTOMER_OWNER("crm_customer_owner",
            c("id"), c("customerId", "customer_id"), c("ownerUserId", "owner_user_id"), c("deptId", "dept_id"),
            c("ownerType", "owner_type"), c("startTime", "start_time"), c("endTime", "end_time"), c("status"),
            c("createBy", "create_by"), c("createTime", "create_time")),
    OPPORTUNITY("crm_opportunity",
            c("id"), c("customerId", "customer_id"), c("contactId", "contact_id"), c("opportunityName", "opportunity_name"),
            c("expectedAmount", "expected_amount"), c("expectedCloseDate", "expected_close_date"), c("stage"), c("winRate", "win_rate"),
            c("competitor"), c("lostReason", "lost_reason"), c("ownerUserId", "owner_user_id"), c("deptId", "dept_id"),
            c("remark"), c("createBy", "create_by"), c("createTime", "create_time"), c("updateBy", "update_by"),
            c("updateTime", "update_time")),
    OPPORTUNITY_STAGE_LOG("crm_opportunity_stage_log",
            c("id"), c("opportunityId", "opportunity_id"), c("fromStage", "from_stage"), c("toStage", "to_stage"),
            c("operatorUserId", "operator_user_id"), c("remark"), c("createBy", "create_by"), c("createTime", "create_time")),
    CONTRACT_TEMPLATE("crm_contract_template",
            c("id"), c("templateName", "template_name"), c("templateType", "template_type"), c("businessScene", "business_scene"),
            c("content"), c("variablesJson", "variables_json"), c("currentVersion", "current_version"), c("status"),
            c("publishTime", "publish_time"), c("remark"), c("createBy", "create_by"), c("createTime", "create_time"),
            c("updateBy", "update_by"), c("updateTime", "update_time")),
    CONTRACT_TEMPLATE_VERSION("crm_contract_tpl_ver",
            c("id"), c("templateId", "template_id"), c("versionNo", "version_no"), c("contentSnapshot", "content_snapshot"),
            c("variablesSnapshot", "variables_snapshot"), c("publishBy", "publish_by"), c("publishTime", "publish_time")),
    CONTRACT("crm_contract",
            c("id"), c("contractNo", "contract_no"), c("customerId", "customer_id"), c("opportunityId", "opportunity_id"),
            c("contractName", "contract_name"), c("contractAmount", "contract_amount"), c("signDate", "sign_date"),
            c("startDate", "start_date"), c("endDate", "end_date"), c("ownerUserId", "owner_user_id"), c("deptId", "dept_id"),
            c("templateId", "template_id"), c("templateVersionId", "template_version_id"), c("contentSnapshot", "content_snapshot"),
            c("status"), c("remark"), c("createBy", "create_by"), c("createTime", "create_time"), c("updateBy", "update_by"),
            c("updateTime", "update_time")),
    CONTRACT_FILE("crm_contract_file",
            c("id"), c("contractId", "contract_id"), c("fileId", "file_id"), c("fileType", "file_type"),
            c("fileName", "file_name"), c("uploadBy", "upload_by"), c("uploadTime", "upload_time")),
    RECEIVABLE("crm_receivable",
            c("id"), c("contractId", "contract_id"), c("customerId", "customer_id"), c("receivableNo", "receivable_no"),
            c("receivableAmount", "receivable_amount"), c("receivedAmount", "received_amount"), c("receivableDate", "receivable_date"),
            c("status"), c("remark"), c("createBy", "create_by"), c("createTime", "create_time"), c("updateBy", "update_by"),
            c("updateTime", "update_time")),
    RECEIPT("crm_receipt",
            c("id"), c("receiptNo", "receipt_no"), c("customerId", "customer_id"), c("contractId", "contract_id"),
            c("receivableId", "receivable_id"), c("receiptAmount", "receipt_amount"), c("receiptDate", "receipt_date"),
            c("paymentMethod", "payment_method"), c("remark"), c("createBy", "create_by"), c("createTime", "create_time"));

    private final String tableName;
    private final List<CrmColumn> columns;
    private final Map<String, CrmColumn> propertyIndex;

    CrmTable(String tableName, CrmColumn... columns)
    {
        this.tableName = tableName;
        this.columns = Collections.unmodifiableList(Arrays.asList(columns));
        this.propertyIndex = this.columns.stream().collect(Collectors.toMap(CrmColumn::getProperty, Function.identity(), (a, b) -> a, LinkedHashMap::new));
    }

    public String getTableName()
    {
        return tableName;
    }

    public List<CrmColumn> getColumns()
    {
        return columns;
    }

    public CrmColumn column(String property)
    {
        return propertyIndex.get(property);
    }

    public boolean hasColumn(String property)
    {
        return propertyIndex.containsKey(property);
    }

    private static CrmColumn c(String property)
    {
        return new CrmColumn(property, property);
    }

    private static CrmColumn c(String property, String column)
    {
        return new CrmColumn(property, column);
    }
}
