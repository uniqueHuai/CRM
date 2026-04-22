<template>
  <section class="page dashboard-page">
    <div class="dashboard-hero">
      <div>
        <p class="eyebrow">第三阶段基础工程</p>
        <h1>Vue3 新业务管理台</h1>
        <p>当前工程已具备登录、动态菜单、权限指令、Axios、布局、字典、上传和通用业务组件，可进入 CRM 前端 MVP。</p>
      </div>
      <el-button type="primary" size="large" @click="$router.push('/crm/workbench')">进入 CRM</el-button>
    </div>
    <div class="metric-grid">
      <div v-for="item in metrics" :key="item.label" class="metric-card">
        <span>{{ item.label }}</span>
        <strong>{{ item.value }}</strong>
        <small>{{ item.hint }}</small>
      </div>
    </div>
  </section>
</template>

<script setup>
const metrics = [
  { label: '工程', value: 'Vue3 + Vite', hint: '独立于 Vue2 后台' },
  { label: '权限', value: 'v-hasPermi', hint: '按钮级显示控制' },
  { label: '菜单', value: '动态路由', hint: '兼容若依 getRouters' },
  { label: '组件', value: '6 组', hint: '支撑 CRM CRUD' }
]
</script>
