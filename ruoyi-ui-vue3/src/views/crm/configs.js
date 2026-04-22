export const dictOptions = {
  leadStatus: [
    { label: '新线索', value: 'NEW' },
    { label: '跟进中', value: 'FOLLOWING' },
    { label: '已转客户', value: 'CONVERTED' },
    { label: '无效', value: 'INVALID' }
  ],
  customerStatus: [
    { label: '潜在', value: 'POTENTIAL' },
    { label: '活跃', value: 'ACTIVE' },
    { label: '成交中', value: 'DEALING' },
    { label: '已签约', value: 'SIGNED' },
    { label: '公海', value: 'POOL' }
  ],
  opportunityStage: [
    { label: '初次接触', value: 'INITIAL_CONTACT' },
    { label: '需求确认', value: 'DEMAND_CONFIRMED' },
    { label: '方案提供', value: 'SOLUTION_PROVIDED' },
    { label: '已报价', value: 'QUOTED' },
    { label: '谈判中', value: 'NEGOTIATION' },
    { label: '赢单', value: 'WON' },
    { label: '输单', value: 'LOST' }
  ],
  templateStatus: [
    { label: '草稿', value: 'DRAFT' },
    { label: '启用', value: 'ENABLED' },
    { label: '停用', value: 'DISABLED' },
    { label: '归档', value: 'ARCHIVED' }
  ],
  contractStatus: [
    { label: '草稿', value: 'DRAFT' },
    { label: '审批中', value: 'APPROVING' },
    { label: '已审批', value: 'APPROVED' },
    { label: '已签约', value: 'SIGNED' },
    { label: '执行中', value: 'EXECUTING' },
    { label: '已完成', value: 'COMPLETED' },
    { label: '已取消', value: 'CANCELLED' }
  ],
  receivableStatus: [
    { label: '待回款', value: 'WAITING' },
    { label: '部分回款', value: 'PARTIAL_RECEIVED' },
    { label: '已回款', value: 'RECEIVED' },
    { label: '逾期', value: 'OVERDUE' }
  ]
}

export const crmConfigs = {
  leads: {
    title: '线索管理',
    subtitle: '查询、新增、编辑、分配和转客户。',
    resource: 'leads',
    permissionBase: 'crm:lead',
    dictType: 'crm_lead_status',
    search: [
      { label: '线索名称', prop: 'leadName' },
      { label: '公司', prop: 'companyName' },
      { label: '状态', prop: 'status', type: 'select', options: dictOptions.leadStatus }
    ],
    columns: [
      { label: '线索名称', prop: 'leadName', minWidth: 140 },
      { label: '公司', prop: 'companyName', minWidth: 160 },
      { label: '联系人', prop: 'contactName', width: 110 },
      { label: '手机号', prop: 'mobile', width: 130 },
      { label: '来源', prop: 'source', width: 110 },
      { label: '状态', prop: 'status', dictType: 'crm_lead_status', width: 110 }
    ],
    fields: [
      { label: '线索名称', prop: 'leadName', required: true },
      { label: '公司名称', prop: 'companyName' },
      { label: '联系人', prop: 'contactName' },
      { label: '手机号', prop: 'mobile' },
      { label: '来源', prop: 'source' },
      { label: '备注', prop: 'remark', type: 'textarea' }
    ],
    actions: ['detail', 'edit', 'assign', 'convert', 'invalid']
  },
  customers: {
    title: '客户管理',
    subtitle: '客户查询、新增、编辑、跟进、释放公海。',
    resource: 'customers',
    permissionBase: 'crm:customer',
    dictType: 'crm_customer_status',
    search: [
      { label: '客户名称', prop: 'customerName' },
      { label: '行业', prop: 'industry' },
      { label: '状态', prop: 'status', type: 'select', options: dictOptions.customerStatus }
    ],
    columns: [
      { label: '客户名称', prop: 'customerName', minWidth: 180 },
      { label: '类型', prop: 'customerType', width: 110 },
      { label: '行业', prop: 'industry', width: 130 },
      { label: '地区', prop: 'region', width: 130 },
      { label: '等级', prop: 'level', width: 100 },
      { label: '状态', prop: 'status', dictType: 'crm_customer_status', width: 110 }
    ],
    fields: [
      { label: '客户名称', prop: 'customerName', required: true },
      { label: '客户类型', prop: 'customerType' },
      { label: '行业', prop: 'industry' },
      { label: '地区', prop: 'region' },
      { label: '来源', prop: 'source' },
      { label: '等级', prop: 'level' },
      { label: '下次跟进', prop: 'nextFollowTime', type: 'datetime' },
      { label: '备注', prop: 'remark', type: 'textarea' }
    ],
    actions: ['detail', 'edit', 'assign', 'release', 'follow']
  },
  opportunities: {
    title: '商机管理',
    subtitle: '商机列表、阶段推进、赢单和输单。',
    resource: 'opportunities',
    permissionBase: 'crm:opportunity',
    dictType: 'crm_opportunity_stage',
    search: [
      { label: '商机名称', prop: 'opportunityName' },
      { label: '客户ID', prop: 'customerId' },
      { label: '阶段', prop: 'stage', type: 'select', options: dictOptions.opportunityStage }
    ],
    columns: [
      { label: '商机名称', prop: 'opportunityName', minWidth: 180 },
      { label: '客户ID', prop: 'customerId', width: 100 },
      { label: '预计金额', prop: 'expectedAmount', width: 120 },
      { label: '预计签单', prop: 'expectedCloseDate', width: 130 },
      { label: '阶段', prop: 'stage', dictType: 'crm_opportunity_stage', width: 130 },
      { label: '赢率', prop: 'winRate', width: 90 }
    ],
    fields: [
      { label: '客户ID', prop: 'customerId', required: true },
      { label: '联系人ID', prop: 'contactId' },
      { label: '商机名称', prop: 'opportunityName', required: true },
      { label: '预计金额', prop: 'expectedAmount', type: 'number' },
      { label: '预计签单', prop: 'expectedCloseDate', type: 'date' },
      { label: '阶段', prop: 'stage', type: 'select', options: dictOptions.opportunityStage },
      { label: '赢率', prop: 'winRate', type: 'number' },
      { label: '竞争对手', prop: 'competitor' },
      { label: '备注', prop: 'remark', type: 'textarea' }
    ],
    actions: ['detail', 'edit', 'stage', 'won', 'lost']
  },
  templates: {
    title: '合同模板',
    subtitle: '模板编辑、发布版本、启停用。',
    resource: 'contract-templates',
    permissionBase: 'crm:contractTemplate',
    dictType: 'crm_contract_status',
    search: [
      { label: '模板名称', prop: 'templateName' },
      { label: '业务场景', prop: 'businessScene' },
      { label: '状态', prop: 'status', type: 'select', options: dictOptions.templateStatus }
    ],
    columns: [
      { label: '模板名称', prop: 'templateName', minWidth: 180 },
      { label: '类型', prop: 'templateType', width: 120 },
      { label: '业务场景', prop: 'businessScene', width: 130 },
      { label: '当前版本', prop: 'currentVersion', width: 100 },
      { label: '状态', prop: 'status', width: 110 }
    ],
    fields: [
      { label: '模板名称', prop: 'templateName', required: true },
      { label: '模板类型', prop: 'templateType' },
      { label: '业务场景', prop: 'businessScene' },
      { label: '变量JSON', prop: 'variablesJson', type: 'textarea' },
      { label: '正文', prop: 'content', type: 'textarea', rows: 8 }
    ],
    actions: ['detail', 'edit', 'publish', 'enable', 'disable', 'versions']
  },
  contracts: {
    title: '合同管理',
    subtitle: '合同草稿、模板生成、审批、签约和附件。',
    resource: 'contracts',
    permissionBase: 'crm:contract',
    dictType: 'crm_contract_status',
    search: [
      { label: '合同名称', prop: 'contractName' },
      { label: '客户ID', prop: 'customerId' },
      { label: '状态', prop: 'status', type: 'select', options: dictOptions.contractStatus }
    ],
    columns: [
      { label: '合同编号', prop: 'contractNo', width: 140 },
      { label: '合同名称', prop: 'contractName', minWidth: 180 },
      { label: '客户ID', prop: 'customerId', width: 100 },
      { label: '金额', prop: 'contractAmount', width: 120 },
      { label: '签约日期', prop: 'signDate', width: 120 },
      { label: '状态', prop: 'status', dictType: 'crm_contract_status', width: 110 }
    ],
    fields: [
      { label: '合同编号', prop: 'contractNo' },
      { label: '客户ID', prop: 'customerId', required: true },
      { label: '商机ID', prop: 'opportunityId' },
      { label: '合同名称', prop: 'contractName', required: true },
      { label: '合同金额', prop: 'contractAmount', type: 'number' },
      { label: '模板ID', prop: 'templateId' },
      { label: '签约日期', prop: 'signDate', type: 'date' },
      { label: '开始日期', prop: 'startDate', type: 'date' },
      { label: '结束日期', prop: 'endDate', type: 'date' },
      { label: '备注', prop: 'remark', type: 'textarea' }
    ],
    actions: ['detail', 'edit', 'fromTemplate', 'submit', 'approve', 'reject', 'sign', 'file']
  },
  receivables: {
    title: '应收和回款',
    subtitle: '应收计划、逾期提醒、回款登记。',
    resource: 'receivables',
    permissionBase: 'crm:receivable',
    dictType: 'crm_receivable_status',
    search: [
      { label: '合同ID', prop: 'contractId' },
      { label: '客户ID', prop: 'customerId' },
      { label: '状态', prop: 'status', type: 'select', options: dictOptions.receivableStatus }
    ],
    columns: [
      { label: '应收编号', prop: 'receivableNo', width: 140 },
      { label: '合同ID', prop: 'contractId', width: 100 },
      { label: '客户ID', prop: 'customerId', width: 100 },
      { label: '应收金额', prop: 'receivableAmount', width: 120 },
      { label: '已收金额', prop: 'receivedAmount', width: 120 },
      { label: '应收日期', prop: 'receivableDate', width: 120 },
      { label: '状态', prop: 'status', dictType: 'crm_receivable_status', width: 120 }
    ],
    fields: [
      { label: '合同ID', prop: 'contractId', required: true },
      { label: '客户ID', prop: 'customerId' },
      { label: '应收编号', prop: 'receivableNo' },
      { label: '应收金额', prop: 'receivableAmount', type: 'number', required: true },
      { label: '应收日期', prop: 'receivableDate', type: 'date' },
      { label: '备注', prop: 'remark', type: 'textarea' }
    ],
    actions: ['detail', 'edit', 'receipt']
  },
  pool: {
    title: '客户公海',
    subtitle: '查看和领取公海客户。',
    resource: 'customer-pool',
    permissionBase: 'crm:customer',
    search: [
      { label: '客户名称', prop: 'customerName' },
      { label: '行业', prop: 'industry' }
    ],
    columns: [
      { label: '客户名称', prop: 'customerName', minWidth: 180 },
      { label: '行业', prop: 'industry', width: 130 },
      { label: '地区', prop: 'region', width: 130 },
      { label: '来源', prop: 'source', width: 110 },
      { label: '入池时间', prop: 'poolTime', width: 170 }
    ],
    fields: [],
    actions: ['detail', 'claim'],
    readonly: true
  }
}
