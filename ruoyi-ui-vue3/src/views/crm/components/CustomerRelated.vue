<template>
  <el-tabs class="related-tabs" model-value="contacts">
    <el-tab-pane label="联系人" name="contacts">
      <el-table :data="contacts" size="small" border>
        <el-table-column prop="contactName" label="姓名" />
        <el-table-column prop="mobile" label="手机号" />
        <el-table-column prop="position" label="职位" />
        <el-table-column prop="isPrimary" label="主联系人" width="100" />
      </el-table>
    </el-tab-pane>
    <el-tab-pane label="跟进记录" name="follows">
      <el-table :data="follows" size="small" border>
        <el-table-column prop="followType" label="方式" width="100" />
        <el-table-column prop="content" label="内容" />
        <el-table-column prop="nextAction" label="下一步" />
      </el-table>
    </el-tab-pane>
    <el-tab-pane label="商机" name="opportunities">
      <el-table :data="opportunities" size="small" border>
        <el-table-column prop="opportunityName" label="商机" />
        <el-table-column prop="expectedAmount" label="金额" />
        <el-table-column prop="stage" label="阶段" />
      </el-table>
    </el-tab-pane>
    <el-tab-pane label="合同" name="contracts">
      <el-table :data="contracts" size="small" border>
        <el-table-column prop="contractName" label="合同" />
        <el-table-column prop="contractAmount" label="金额" />
        <el-table-column prop="status" label="状态" />
      </el-table>
    </el-tab-pane>
  </el-tabs>
</template>

<script setup>
import { onMounted, ref, watch } from 'vue'
import { getCrmPath, listCrm } from '@/api/crm'

const props = defineProps({
  customerId: { type: [String, Number], required: true }
})

const contacts = ref([])
const follows = ref([])
const opportunities = ref([])
const contracts = ref([])

async function load() {
  contacts.value = await getCrmPath(`customers/${props.customerId}/contacts`).then((res) => res.rows || res.data || [])
  follows.value = await listCrm('follow-records', { customerId: props.customerId }).then((res) => res.rows || res.data || [])
  opportunities.value = await listCrm('opportunities', { customerId: props.customerId }).then((res) => res.rows || res.data || [])
  contracts.value = await listCrm('contracts', { customerId: props.customerId }).then((res) => res.rows || res.data || [])
}

onMounted(load)
watch(() => props.customerId, load)
</script>
