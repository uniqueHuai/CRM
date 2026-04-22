<template>
  <div class="tags-view">
    <router-link
      v-for="tag in tags"
      :key="tag.fullPath"
      :to="tag.fullPath"
      class="tag"
      :class="{ active: tag.fullPath === route.fullPath }"
    >
      {{ tag.title }}
      <el-icon v-if="!tag.affix" @click.prevent="close(tag)"><Close /></el-icon>
    </router-link>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()
const tags = ref([{ fullPath: '/dashboard', title: '工作台', affix: true }])

watch(
  () => route.fullPath,
  () => {
    if (route.meta?.title && !route.meta?.hidden && !tags.value.some((item) => item.fullPath === route.fullPath)) {
      tags.value.push({ fullPath: route.fullPath, title: route.meta.title, affix: route.meta.affix })
    }
  },
  { immediate: true }
)

function close(tag) {
  tags.value = tags.value.filter((item) => item.fullPath !== tag.fullPath)
  if (route.fullPath === tag.fullPath) {
    router.push(tags.value.at(-1)?.fullPath || '/dashboard')
  }
}
</script>
