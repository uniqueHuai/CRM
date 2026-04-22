<template>
  <div class="admin-shell">
    <aside class="shell-sidebar" :class="{ collapsed }">
      <div class="brand">
        <div class="brand-mark">Z</div>
        <div v-if="!collapsed" class="brand-copy">
          <strong>ZZ CRM</strong>
          <span>Vue3 Admin</span>
        </div>
      </div>
      <el-scrollbar class="menu-scroll">
        <SidebarMenu :routes="visibleRoutes" :collapse="collapsed" />
      </el-scrollbar>
    </aside>
    <section class="shell-main">
      <header class="shell-topbar">
        <div class="topbar-left">
          <el-button text circle @click="collapsed = !collapsed">
            <el-icon><Fold v-if="!collapsed" /><Expand v-else /></el-icon>
          </el-button>
          <Breadcrumb />
        </div>
        <div class="topbar-right">
          <el-button text @click="refreshRoute">
            <el-icon><Refresh /></el-icon>
          </el-button>
          <el-dropdown>
            <span class="user-entry">
              <el-avatar :size="30">{{ initials }}</el-avatar>
              <span>{{ user.state.name || '后台用户' }}</span>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="$router.push('/profile')">个人中心</el-dropdown-item>
                <el-dropdown-item divided @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </header>
      <TagsView />
      <main class="shell-content">
        <router-view v-slot="{ Component }">
          <transition name="fade-slide" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </main>
    </section>
  </div>
</template>

<script setup>
import { computed, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import Breadcrumb from './parts/Breadcrumb.vue'
import SidebarMenu from './parts/SidebarMenu.vue'
import TagsView from './parts/TagsView.vue'
import { useUserStore } from '@/store/user'

const collapsed = ref(false)
const route = useRoute()
const router = useRouter()
const user = useUserStore()

const visibleRoutes = computed(() => user.state.routes.filter((item) => !item.hidden))
const initials = computed(() => (user.state.name || 'U').slice(0, 1).toUpperCase())

function refreshRoute() {
  router.replace({ path: `/redirect${route.fullPath}` })
}

async function handleLogout() {
  await user.logout()
  router.push('/login')
}
</script>
