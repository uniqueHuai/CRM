<template>
  <el-tag :type="current.type || 'info'" effect="light">{{ current.label || value || '-' }}</el-tag>
</template>

<script setup>
import { computed, onMounted, ref, watch } from 'vue'
import { getDictData } from '@/api/dict'

const props = defineProps({
  dictType: { type: String, required: true },
  value: { type: [String, Number], default: '' }
})

const options = ref([])
const current = computed(() => options.value.find((item) => String(item.value) === String(props.value)) || {})

async function load() {
  options.value = await getDictData(props.dictType)
}

onMounted(load)
watch(() => props.dictType, load)
</script>
