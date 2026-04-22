<template>
  <el-menu
    class="sidebar-menu"
    :collapse="collapse"
    :default-active="$route.path"
    router
    unique-opened
  >
    <template v-for="item in routes" :key="item.path">
      <SidebarItem :item="item" />
    </template>
  </el-menu>
</template>

<script setup>
import SidebarItem from './SidebarItem.vue'

defineProps({
  routes: { type: Array, default: () => [] },
  collapse: Boolean
})
</script>
