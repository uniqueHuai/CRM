<template>
  <el-form class="search-form" :model="modelValue" inline label-width="88px">
    <template v-for="field in fields" :key="field.prop">
      <el-form-item :label="field.label">
        <el-select v-if="field.type === 'select'" :model-value="modelValue[field.prop]" clearable filterable @update:model-value="update(field.prop, $event)">
          <el-option v-for="option in field.options || []" :key="option.value" :label="option.label" :value="option.value" />
        </el-select>
        <el-date-picker v-else-if="field.type === 'date'" :model-value="modelValue[field.prop]" value-format="YYYY-MM-DD" @update:model-value="update(field.prop, $event)" />
        <el-input v-else :model-value="modelValue[field.prop]" clearable :placeholder="field.placeholder || `请输入${field.label}`" @update:model-value="update(field.prop, $event)" />
      </el-form-item>
    </template>
    <el-form-item>
      <el-button type="primary" @click="$emit('search')">查询</el-button>
      <el-button @click="$emit('reset')">重置</el-button>
    </el-form-item>
  </el-form>
</template>

<script setup>
const props = defineProps({
  modelValue: { type: Object, required: true },
  fields: { type: Array, default: () => [] }
})

const emit = defineEmits(['update:modelValue', 'search', 'reset'])

function update(prop, value) {
  emit('update:modelValue', { ...props.modelValue, [prop]: value })
}
</script>
