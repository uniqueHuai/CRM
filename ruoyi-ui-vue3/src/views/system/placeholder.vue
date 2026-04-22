<template>
  <section class="page">
    <BusinessList :title="$route.meta.title" subtitle="页面壳已接入动态路由，第四阶段补充具体 CRUD 业务实现。">
      <el-empty description="业务页面待实现">
        <el-button type="primary" @click="$router.push('/crm/workbench')">返回 CRM 工作台</el-button>
      </el-empty>
    </BusinessList>
  </section>
</template>

<script setup>
import BusinessList from '@/components/business/BusinessList.vue'
</script>
