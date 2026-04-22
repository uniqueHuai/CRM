<template>
  <BusinessList title="回款记录" subtitle="展示 /admin/crm/receipts 返回的回款流水。">
    <template #toolbar>
      <el-button @click="load">刷新回款</el-button>
    </template>
    <el-table v-loading="loading" :data="rows" border>
      <el-table-column prop="receiptNo" label="回款编号" width="150" />
      <el-table-column prop="contractId" label="合同ID" width="100" />
      <el-table-column prop="customerId" label="客户ID" width="100" />
      <el-table-column prop="receivableId" label="应收ID" width="100" />
      <el-table-column prop="receiptAmount" label="回款金额" width="120" />
      <el-table-column prop="receiptDate" label="回款日期" width="130" />
      <el-table-column prop="paymentMethod" label="支付方式" />
      <el-table-column prop="remark" label="备注" />
    </el-table>
  </BusinessList>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import BusinessList from '@/components/business/BusinessList.vue'
import { listCrm } from '@/api/crm'

const loading = ref(false)
const rows = ref([])

async function load() {
  loading.value = true
  try {
    rows.value = await listCrm('receipts', { pageNum: 1, pageSize: 10 }).then((res) => res.rows || res.data || [])
  } finally {
    loading.value = false
  }
}

onMounted(load)
</script>
