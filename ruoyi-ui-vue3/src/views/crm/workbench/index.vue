<template>
  <section class="page">
    <BusinessList title="CRM 菜单入口" subtitle="第四阶段 CRM 页面将在这些入口下展开。">
      <template #toolbar>
        <el-button type="primary" @click="$router.push('/crm/leads')">查看线索</el-button>
        <el-button @click="load">刷新指标</el-button>
      </template>
      <div class="crm-entry-grid">
        <article v-for="item in entries" :key="item.title" class="entry-card" @click="$router.push(item.path)">
          <el-icon><component :is="item.icon" /></el-icon>
          <strong>{{ item.title }}</strong>
          <span>{{ item.desc }}</span>
          <StatusTag :dict-type="item.dict" :value="item.value" />
        </article>
      </div>
    </BusinessList>
    <div class="metric-grid">
      <div v-for="item in metrics" :key="item.label" class="metric-card">
        <span>{{ item.label }}</span>
        <strong>{{ item.value }}</strong>
        <small>{{ item.hint }}</small>
      </div>
    </div>
  </section>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import BusinessList from '@/components/business/BusinessList.vue'
import StatusTag from '@/components/business/StatusTag.vue'
import { listCrm } from '@/api/crm'

const entries = [
  { title: '线索管理', desc: '线索新增、分配、转客户', path: '/crm/leads', icon: 'Tickets', dict: 'crm_lead_status', value: 'NEW' },
  { title: '客户管理', desc: '客户详情、跟进、公海', path: '/crm/customers', icon: 'OfficeBuilding', dict: 'crm_customer_status', value: 'ACTIVE' },
  { title: '商机管理', desc: '阶段推进、赢单、输单', path: '/crm/opportunities', icon: 'Aim', dict: 'crm_opportunity_stage', value: 'NEGOTIATION' },
  { title: '合同回款', desc: '模板、合同、应收、回款', path: '/crm/contracts', icon: 'Document', dict: 'crm_contract_status', value: 'SIGNED' }
]

const leads = ref([])
const customers = ref([])
const opportunities = ref([])
const receivables = ref([])

const metrics = computed(() => [
  { label: '今日跟进', value: '-', hint: '跟进接口已接入，待后端统计接口替换' },
  { label: '线索总数', value: leads.value.length, hint: '来自 /leads' },
  { label: '活跃客户', value: customers.value.filter((item) => item.status === 'ACTIVE').length, hint: '来自 /customers' },
  { label: '待推进商机', value: opportunities.value.filter((item) => !['WON', 'LOST'].includes(item.stage)).length, hint: '来自 /opportunities' },
  { label: '待回款', value: receivables.value.filter((item) => ['WAITING', 'PARTIAL_RECEIVED', 'OVERDUE'].includes(item.status)).length, hint: '来自 /receivables' }
])

async function load() {
  const [leadRes, customerRes, opportunityRes, receivableRes] = await Promise.all([
    listCrm('leads', { pageNum: 1, pageSize: 100 }),
    listCrm('customers', { pageNum: 1, pageSize: 100 }),
    listCrm('opportunities', { pageNum: 1, pageSize: 100 }),
    listCrm('receivables', { pageNum: 1, pageSize: 100 })
  ])
  leads.value = leadRes.rows || leadRes.data || []
  customers.value = customerRes.rows || customerRes.data || []
  opportunities.value = opportunityRes.rows || opportunityRes.data || []
  receivables.value = receivableRes.rows || receivableRes.data || []
}

onMounted(load)
</script>
