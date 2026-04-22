<template>
  <section class="page">
    <BusinessList title="个人中心" subtitle="第三阶段预留页面，后续对接用户资料接口。">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="用户">{{ user.state.name }}</el-descriptions-item>
        <el-descriptions-item label="角色">{{ user.state.roles.join(', ') || '-' }}</el-descriptions-item>
        <el-descriptions-item label="权限数">{{ user.state.permissions.length }}</el-descriptions-item>
      </el-descriptions>
    </BusinessList>
  </section>
</template>

<script setup>
import BusinessList from '@/components/business/BusinessList.vue'
import { useUserStore } from '@/store/user'

const user = useUserStore()
</script>
