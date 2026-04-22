<template>
  <el-form ref="formRef" :model="model" :rules="rules" label-width="110px">
    <el-row :gutter="16">
      <el-col v-for="field in fields" :key="field.prop" :span="field.type === 'textarea' ? 24 : 12">
        <el-form-item :label="field.label" :prop="field.prop">
          <el-select v-if="field.type === 'select'" v-model="model[field.prop]" clearable filterable>
            <el-option v-for="option in field.options || []" :key="option.value" :label="option.label" :value="option.value" />
          </el-select>
          <el-date-picker v-else-if="field.type === 'date'" v-model="model[field.prop]" value-format="YYYY-MM-DD" />
          <el-date-picker v-else-if="field.type === 'datetime'" v-model="model[field.prop]" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" />
          <el-input-number v-else-if="field.type === 'number'" v-model="model[field.prop]" :min="0" controls-position="right" />
          <el-input v-else-if="field.type === 'textarea'" v-model="model[field.prop]" type="textarea" :rows="field.rows || 4" />
          <el-input v-else v-model="model[field.prop]" />
        </el-form-item>
      </el-col>
    </el-row>
  </el-form>
</template>

<script setup>
import { computed, ref } from 'vue'

const props = defineProps({
  fields: { type: Array, default: () => [] },
  model: { type: Object, required: true }
})

const formRef = ref()
const rules = computed(() => {
  const result = {}
  props.fields.forEach((field) => {
    if (field.required) {
      result[field.prop] = [{ required: true, message: `请输入${field.label}`, trigger: 'blur' }]
    }
  })
  return result
})

async function validate() {
  await formRef.value.validate()
}

defineExpose({ validate })
</script>
