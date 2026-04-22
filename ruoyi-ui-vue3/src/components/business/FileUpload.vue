<template>
  <el-upload
    drag
    :auto-upload="false"
    :limit="limit"
    :file-list="fileList"
    @change="handleChange"
    @remove="handleRemove"
  >
    <el-icon class="el-icon--upload"><UploadFilled /></el-icon>
    <div class="el-upload__text">拖拽文件到此处，或 <em>点击选择</em></div>
    <template #tip>
      <div class="el-upload__tip">用于合同附件等业务文件，提交时会调用文件服务。</div>
    </template>
  </el-upload>
</template>

<script setup>
import { ref } from 'vue'
import { uploadFile } from '@/api/upload'

defineProps({
  limit: { type: Number, default: 5 }
})

const emit = defineEmits(['uploaded'])
const fileList = ref([])

function handleChange(file, files) {
  fileList.value = files
}

function handleRemove(file, files) {
  fileList.value = files
}

async function submit() {
  const uploaded = []
  for (const item of fileList.value) {
    if (!item.raw) continue
    const data = new FormData()
    data.append('file', item.raw)
    uploaded.push(await uploadFile(data))
  }
  emit('uploaded', uploaded)
  return uploaded
}

defineExpose({ submit })
</script>
