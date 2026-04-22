package com.ruoyi.crm.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.web.controller.BaseController;
import com.ruoyi.common.core.web.domain.AjaxResult;
import com.ruoyi.common.core.web.page.TableDataInfo;
import com.ruoyi.common.log.annotation.Log;
import com.ruoyi.common.log.enums.BusinessType;
import com.ruoyi.common.security.annotation.RequiresPermissions;
import com.ruoyi.crm.service.CrmMvpService;
import com.ruoyi.crm.support.CrmTable;

/**
 * CRM backend MVP APIs.
 *
 * Gateway strips /admin/crm, so service-local paths start from business resource names.
 *
 * @author ruoyi
 */
@RestController
public class CrmMvpController extends BaseController
{
    @Autowired
    private CrmMvpService crmService;

    @RequiresPermissions("crm:lead:list")
    @GetMapping("/leads")
    public TableDataInfo leads(@RequestParam Map<String, Object> query)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.LEAD, query, true));
    }

    @RequiresPermissions("crm:lead:query")
    @GetMapping("/leads/{id}")
    public AjaxResult lead(@PathVariable Long id)
    {
        return success(crmService.get(CrmTable.LEAD, id, true));
    }

    @RequiresPermissions("crm:lead:add")
    @Log(title = "CRM线索", businessType = BusinessType.INSERT)
    @PostMapping("/leads")
    public AjaxResult addLead(@RequestBody Map<String, Object> body)
    {
        return successId(crmService.create(CrmTable.LEAD, body));
    }

    @RequiresPermissions("crm:lead:edit")
    @Log(title = "CRM线索", businessType = BusinessType.UPDATE)
    @PutMapping("/leads/{id}")
    public AjaxResult editLead(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.update(CrmTable.LEAD, id, body));
    }

    @RequiresPermissions("crm:lead:assign")
    @PostMapping("/leads/{id}/assign")
    public AjaxResult assignLead(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.assignLead(id, body));
    }

    @RequiresPermissions("crm:lead:convert")
    @PostMapping("/leads/{id}/convert")
    public AjaxResult convertLead(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return success(crmService.convertLead(id, body));
    }

    @RequiresPermissions("crm:lead:edit")
    @PostMapping("/leads/{id}/invalid")
    public AjaxResult invalidLead(@PathVariable Long id)
    {
        return toAjax(crmService.invalidLead(id));
    }

    @RequiresPermissions("crm:customer:list")
    @GetMapping("/customers")
    public TableDataInfo customers(@RequestParam Map<String, Object> query)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.CUSTOMER, query, true));
    }

    @RequiresPermissions("crm:customer:query")
    @GetMapping("/customers/{id}")
    public AjaxResult customer(@PathVariable Long id)
    {
        return success(crmService.get(CrmTable.CUSTOMER, id, true));
    }

    @RequiresPermissions("crm:customer:add")
    @PostMapping("/customers")
    public AjaxResult addCustomer(@RequestBody Map<String, Object> body)
    {
        return successId(crmService.create(CrmTable.CUSTOMER, body));
    }

    @RequiresPermissions("crm:customer:edit")
    @PutMapping("/customers/{id}")
    public AjaxResult editCustomer(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.update(CrmTable.CUSTOMER, id, body));
    }

    @RequiresPermissions("crm:customer:assign")
    @PostMapping("/customers/{id}/assign")
    public AjaxResult assignCustomer(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.assignCustomer(id, body));
    }

    @RequiresPermissions("crm:customer:release")
    @PostMapping("/customers/{id}/release")
    public AjaxResult releaseCustomer(@PathVariable Long id, @RequestBody(required = false) Map<String, Object> body)
    {
        return toAjax(crmService.releaseCustomer(id, blank(body)));
    }

    @RequiresPermissions("crm:customer:pool")
    @GetMapping("/customer-pool")
    public TableDataInfo customerPool(@RequestParam Map<String, Object> query)
    {
        query.put("status", "POOL");
        startPage();
        return getDataTable(crmService.list(CrmTable.CUSTOMER, query, false));
    }

    @RequiresPermissions("crm:customer:claim")
    @PostMapping("/customer-pool/{customerId}/claim")
    public AjaxResult claimCustomer(@PathVariable Long customerId, @RequestBody(required = false) Map<String, Object> body)
    {
        return toAjax(crmService.claimCustomer(customerId, blank(body)));
    }

    @RequiresPermissions("crm:contact:list")
    @GetMapping("/customers/{customerId}/contacts")
    public TableDataInfo contacts(@PathVariable Long customerId)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.CONTACT, Map.of("customerId", customerId), false));
    }

    @RequiresPermissions("crm:contact:add")
    @PostMapping("/customers/{customerId}/contacts")
    public AjaxResult addContact(@PathVariable Long customerId, @RequestBody Map<String, Object> body)
    {
        body.put("customerId", customerId);
        return successId(crmService.create(CrmTable.CONTACT, body));
    }

    @RequiresPermissions("crm:contact:edit")
    @PutMapping("/contacts/{id}")
    public AjaxResult editContact(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.update(CrmTable.CONTACT, id, body));
    }

    @RequiresPermissions("crm:follow:list")
    @GetMapping("/follow-records")
    public TableDataInfo followRecords(@RequestParam Map<String, Object> query)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.FOLLOW_RECORD, query, true));
    }

    @RequiresPermissions("crm:follow:add")
    @PostMapping("/follow-records")
    public AjaxResult addFollowRecord(@RequestBody Map<String, Object> body)
    {
        return successId(crmService.createFollow(body));
    }

    @RequiresPermissions("crm:opportunity:list")
    @GetMapping("/opportunities")
    public TableDataInfo opportunities(@RequestParam Map<String, Object> query)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.OPPORTUNITY, query, true));
    }

    @RequiresPermissions("crm:opportunity:query")
    @GetMapping("/opportunities/{id}")
    public AjaxResult opportunity(@PathVariable Long id)
    {
        return success(crmService.get(CrmTable.OPPORTUNITY, id, true));
    }

    @RequiresPermissions("crm:opportunity:add")
    @PostMapping("/opportunities")
    public AjaxResult addOpportunity(@RequestBody Map<String, Object> body)
    {
        return successId(crmService.create(CrmTable.OPPORTUNITY, body));
    }

    @RequiresPermissions("crm:opportunity:edit")
    @PutMapping("/opportunities/{id}")
    public AjaxResult editOpportunity(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.update(CrmTable.OPPORTUNITY, id, body));
    }

    @RequiresPermissions("crm:opportunity:stage")
    @PostMapping("/opportunities/{id}/stage")
    public AjaxResult changeStage(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.changeOpportunityStage(id, String.valueOf(body.get("stage")), body));
    }

    @RequiresPermissions("crm:opportunity:won")
    @PostMapping("/opportunities/{id}/won")
    public AjaxResult wonOpportunity(@PathVariable Long id, @RequestBody(required = false) Map<String, Object> body)
    {
        return toAjax(crmService.wonOpportunity(id, blank(body)));
    }

    @RequiresPermissions("crm:opportunity:lost")
    @PostMapping("/opportunities/{id}/lost")
    public AjaxResult lostOpportunity(@PathVariable Long id, @RequestBody(required = false) Map<String, Object> body)
    {
        return toAjax(crmService.lostOpportunity(id, blank(body)));
    }

    @RequiresPermissions("crm:contractTemplate:list")
    @GetMapping("/contract-templates")
    public TableDataInfo templates(@RequestParam Map<String, Object> query)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.CONTRACT_TEMPLATE, query, false));
    }

    @RequiresPermissions("crm:contractTemplate:query")
    @GetMapping("/contract-templates/{id}")
    public AjaxResult template(@PathVariable Long id)
    {
        return success(crmService.get(CrmTable.CONTRACT_TEMPLATE, id, false));
    }

    @RequiresPermissions("crm:contractTemplate:add")
    @PostMapping("/contract-templates")
    public AjaxResult addTemplate(@RequestBody Map<String, Object> body)
    {
        return successId(crmService.create(CrmTable.CONTRACT_TEMPLATE, body));
    }

    @RequiresPermissions("crm:contractTemplate:edit")
    @PutMapping("/contract-templates/{id}")
    public AjaxResult editTemplate(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.update(CrmTable.CONTRACT_TEMPLATE, id, body));
    }

    @RequiresPermissions("crm:contractTemplate:publish")
    @PostMapping("/contract-templates/{id}/publish")
    public AjaxResult publishTemplate(@PathVariable Long id)
    {
        return success(crmService.publishTemplate(id));
    }

    @RequiresPermissions("crm:contractTemplate:edit")
    @PostMapping("/contract-templates/{id}/enable")
    public AjaxResult enableTemplate(@PathVariable Long id)
    {
        return toAjax(crmService.setTemplateStatus(id, "ENABLED"));
    }

    @RequiresPermissions("crm:contractTemplate:edit")
    @PostMapping("/contract-templates/{id}/disable")
    public AjaxResult disableTemplate(@PathVariable Long id)
    {
        return toAjax(crmService.setTemplateStatus(id, "DISABLED"));
    }

    @RequiresPermissions("crm:contractTemplate:query")
    @GetMapping("/contract-templates/{id}/versions")
    public TableDataInfo templateVersions(@PathVariable Long id)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.CONTRACT_TEMPLATE_VERSION, Map.of("templateId", id), false));
    }

    @RequiresPermissions("crm:contract:list")
    @GetMapping("/contracts")
    public TableDataInfo contracts(@RequestParam Map<String, Object> query)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.CONTRACT, query, true));
    }

    @RequiresPermissions("crm:contract:query")
    @GetMapping("/contracts/{id}")
    public AjaxResult contract(@PathVariable Long id)
    {
        return success(crmService.get(CrmTable.CONTRACT, id, true));
    }

    @RequiresPermissions("crm:contract:add")
    @PostMapping("/contracts")
    public AjaxResult addContract(@RequestBody Map<String, Object> body)
    {
        return successId(crmService.create(CrmTable.CONTRACT, body));
    }

    @RequiresPermissions("crm:contract:add")
    @PostMapping("/contracts/from-template")
    public AjaxResult addContractFromTemplate(@RequestBody Map<String, Object> body)
    {
        return successId(crmService.createContractFromTemplate(body));
    }

    @RequiresPermissions("crm:contract:edit")
    @PutMapping("/contracts/{id}")
    public AjaxResult editContract(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.update(CrmTable.CONTRACT, id, body));
    }

    @RequiresPermissions("crm:contract:approve")
    @PostMapping("/contracts/{id}/submit-approval")
    public AjaxResult submitContract(@PathVariable Long id)
    {
        return toAjax(crmService.submitContract(id));
    }

    @RequiresPermissions("crm:contract:approve")
    @PostMapping("/contracts/{id}/approve")
    public AjaxResult approveContract(@PathVariable Long id)
    {
        return toAjax(crmService.approveContract(id));
    }

    @RequiresPermissions("crm:contract:approve")
    @PostMapping("/contracts/{id}/reject")
    public AjaxResult rejectContract(@PathVariable Long id)
    {
        return toAjax(crmService.rejectContract(id));
    }

    @RequiresPermissions("crm:contract:sign")
    @PostMapping("/contracts/{id}/sign")
    public AjaxResult signContract(@PathVariable Long id)
    {
        return toAjax(crmService.signContract(id));
    }

    @RequiresPermissions("crm:contract:file")
    @PostMapping("/contracts/{id}/files")
    public AjaxResult addContractFile(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        body.put("contractId", id);
        return successId(crmService.create(CrmTable.CONTRACT_FILE, body));
    }

    @RequiresPermissions("crm:receivable:list")
    @GetMapping("/receivables")
    public TableDataInfo receivables(@RequestParam Map<String, Object> query)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.RECEIVABLE, query, false));
    }

    @RequiresPermissions("crm:receivable:add")
    @PostMapping("/receivables")
    public AjaxResult addReceivable(@RequestBody Map<String, Object> body)
    {
        return successId(crmService.createReceivable(body));
    }

    @RequiresPermissions("crm:receivable:edit")
    @PutMapping("/receivables/{id}")
    public AjaxResult editReceivable(@PathVariable Long id, @RequestBody Map<String, Object> body)
    {
        return toAjax(crmService.update(CrmTable.RECEIVABLE, id, body));
    }

    @RequiresPermissions("crm:receipt:list")
    @GetMapping("/receipts")
    public TableDataInfo receipts(@RequestParam Map<String, Object> query)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.RECEIPT, query, false));
    }

    @RequiresPermissions("crm:receipt:add")
    @PostMapping("/receipts")
    public AjaxResult addReceipt(@RequestBody Map<String, Object> body)
    {
        return successId(crmService.createReceipt(body));
    }

    @RequiresPermissions("crm:receipt:list")
    @GetMapping("/contracts/{contractId}/receipts")
    public TableDataInfo contractReceipts(@PathVariable Long contractId)
    {
        startPage();
        return getDataTable(crmService.list(CrmTable.RECEIPT, Map.of("contractId", contractId), false));
    }

    private AjaxResult successId(Long id)
    {
        AjaxResult result = AjaxResult.success();
        result.put("id", id);
        return result;
    }

    private Map<String, Object> blank(Map<String, Object> body)
    {
        return body == null ? new HashMap<>() : body;
    }
}
