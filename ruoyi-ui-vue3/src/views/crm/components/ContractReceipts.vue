<template>
  <div class="related-tabs">
    <h3>合同回款</h3>
    <el-table :data="receipts" size="small" border>
      <el-table-column prop="receiptNo" label="回款编号" width="140" />
      <el-table-column prop="receiptAmount" label="金额" width="120" />
      <el-table-column prop="receiptDate" label="日期" width="120" />
      <el-table-column prop="paymentMethod" label="方式" />
    </el-table>
  </div>
</template>

<script setup>
import { onMounted, ref, watch } from 'vue'
import { getCrmPath } from '@/api/crm'

const props = defineProps({
  contractId: { type: [String, Number], required: true }
})

const receipts = ref([])

async function load() {
  receipts.value = await getCrmPath(`contracts/${props.contractId}/receipts`).then((res) => res.rows || res.data || [])
}

onMounted(load)
watch(() => props.contractId, load)
</script>
