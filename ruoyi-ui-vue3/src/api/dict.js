import request from './request'

const localDicts = {
  crm_lead_status: [
    { label: '新线索', value: 'NEW', type: 'info' },
    { label: '跟进中', value: 'FOLLOWING', type: 'warning' },
    { label: '已转客户', value: 'CONVERTED', type: 'success' },
    { label: '无效', value: 'INVALID', type: 'danger' }
  ],
  crm_customer_status: [
    { label: '潜在', value: 'POTENTIAL', type: 'info' },
    { label: '活跃', value: 'ACTIVE', type: 'success' },
    { label: '成交中', value: 'DEALING', type: 'warning' },
    { label: '已签约', value: 'SIGNED', type: 'success' },
    { label: '公海', value: 'POOL', type: 'danger' }
  ],
  crm_opportunity_stage: [
    { label: '初次接触', value: 'INITIAL_CONTACT', type: 'info' },
    { label: '需求确认', value: 'DEMAND_CONFIRMED', type: 'primary' },
    { label: '方案提供', value: 'SOLUTION_PROVIDED', type: 'primary' },
    { label: '已报价', value: 'QUOTED', type: 'warning' },
    { label: '谈判中', value: 'NEGOTIATION', type: 'warning' },
    { label: '赢单', value: 'WON', type: 'success' },
    { label: '输单', value: 'LOST', type: 'danger' }
  ],
  crm_contract_status: [
    { label: '草稿', value: 'DRAFT', type: 'info' },
    { label: '审批中', value: 'APPROVING', type: 'warning' },
    { label: '已审批', value: 'APPROVED', type: 'primary' },
    { label: '已签约', value: 'SIGNED', type: 'success' },
    { label: '已取消', value: 'CANCELLED', type: 'danger' }
  ],
  crm_receivable_status: [
    { label: '待回款', value: 'WAITING', type: 'warning' },
    { label: '部分回款', value: 'PARTIAL_RECEIVED', type: 'primary' },
    { label: '已回款', value: 'RECEIVED', type: 'success' },
    { label: '逾期', value: 'OVERDUE', type: 'danger' }
  ]
}

export function getDictData(dictType) {
  if (localDicts[dictType]) {
    return Promise.resolve(localDicts[dictType])
  }
  return request({
    url: `/system/dict/data/type/${dictType}`,
    method: 'get'
  }).then((res) => (res.data || []).map((item) => ({
    label: item.dictLabel,
    value: item.dictValue,
    type: item.listClass || ''
  })))
}
