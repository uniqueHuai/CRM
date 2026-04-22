<template>
  <el-dialog :model-value="modelValue" :title="title" width="640px" destroy-on-close @update:model-value="$emit('update:modelValue', $event)">
    <slot />
    <template #footer>
      <el-button @click="$emit('update:modelValue', false)">取消</el-button>
      <el-button type="primary" :loading="loading" @click="$emit('confirm')">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
defineProps({
  modelValue: Boolean,
  title: { type: String, default: '编辑' },
  loading: Boolean
})

defineEmits(['update:modelValue', 'confirm'])
</script>
