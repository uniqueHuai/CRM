<template>
  <div class="related-tabs">
    <h3>模板版本</h3>
    <el-table :data="versions" size="small" border>
      <el-table-column prop="versionNo" label="版本号" width="100" />
      <el-table-column prop="publishBy" label="发布人" width="120" />
      <el-table-column prop="publishTime" label="发布时间" width="180" />
      <el-table-column prop="contentSnapshot" label="正文快照" />
    </el-table>
  </div>
</template>

<script setup>
import { onMounted, ref, watch } from 'vue'
import { getCrmPath } from '@/api/crm'

const props = defineProps({
  templateId: { type: [String, Number], required: true }
})

const versions = ref([])

async function load() {
  versions.value = await getCrmPath(`contract-templates/${props.templateId}/versions`).then((res) => res.rows || res.data || [])
}

onMounted(load)
watch(() => props.templateId, load)
</script>
