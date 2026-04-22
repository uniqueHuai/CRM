<template>
  <el-sub-menu v-if="menuChildren.length" :index="resolvePath(item.path)">
    <template #title>
      <el-icon><component :is="item.meta?.icon || 'Menu'" /></el-icon>
      <span>{{ item.meta?.title || item.name }}</span>
    </template>
    <SidebarItem v-for="child in menuChildren" :key="child.path" :item="child" :base-path="resolvePath(item.path)" />
  </el-sub-menu>
  <el-menu-item v-else :index="resolvePath(item.path)">
    <el-icon><component :is="item.meta?.icon || 'Menu'" /></el-icon>
    <span>{{ item.meta?.title || item.name }}</span>
  </el-menu-item>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  item: { type: Object, required: true },
  basePath: { type: String, default: '' }
})

const menuChildren = computed(() => (props.item.children || []).filter((item) => !item.hidden))

function resolvePath(path) {
  if (!props.basePath || path?.startsWith('/')) {
    return path
  }
  return `${props.basePath}/${path}`.replace(/\/+/g, '/')
}
</script>
