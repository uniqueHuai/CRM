<template>
  <el-drawer :model-value="modelValue" :title="title" size="520px" @update:model-value="$emit('update:modelValue', $event)">
    <slot />
  </el-drawer>
</template>

<script setup>
defineProps({
  modelValue: Boolean,
  title: { type: String, default: '详情' }
})

defineEmits(['update:modelValue'])
</script>
