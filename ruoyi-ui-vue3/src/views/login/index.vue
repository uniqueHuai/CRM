<template>
  <main class="login-page">
    <section class="login-hero">
      <p class="eyebrow">RuoYi Cloud / Business Admin</p>
      <h1>把新增业务后台从系统管理中解耦出来。</h1>
      <p class="hero-copy">Vue3 管理台专注承载 CRM、商城、订单、支付、客服和 AI 业务页面，保留原 Vue2 后台处理系统管理。</p>
      <div class="hero-grid">
        <span>动态菜单</span>
        <span>按钮权限</span>
        <span>CRM 入口</span>
        <span>业务组件</span>
      </div>
    </section>
    <section class="login-card">
      <h2>登录后台</h2>
      <p>使用若依后台账号登录。</p>
      <el-form ref="loginFormRef" :model="form" :rules="rules" size="large" @keyup.enter="handleLogin">
        <el-form-item prop="username">
          <el-input v-model="form.username" placeholder="账号" prefix-icon="User" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="form.password" type="password" show-password placeholder="密码" prefix-icon="Lock" />
        </el-form-item>
        <el-form-item prop="code" v-if="captchaEnabled">
          <div class="captcha-row">
            <el-input v-model="form.code" placeholder="验证码" prefix-icon="Key" />
            <img :src="captchaImage" alt="验证码" @click="loadCaptcha" />
          </div>
        </el-form-item>
        <el-button class="login-button" type="primary" :loading="loading" @click="handleLogin">进入 Vue3 后台</el-button>
      </el-form>
    </section>
  </main>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { getCodeImg } from '@/api/login'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const user = useUserStore()
const loginFormRef = ref()
const loading = ref(false)
const captchaEnabled = ref(false)
const captchaImage = ref('')

const form = reactive({
  username: 'admin',
  password: 'admin123',
  code: '',
  uuid: ''
})

const rules = {
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

async function loadCaptcha() {
  try {
    const res = await getCodeImg()
    captchaEnabled.value = res.captchaEnabled !== false
    captchaImage.value = `data:image/gif;base64,${res.img}`
    form.uuid = res.uuid
  } catch {
    captchaEnabled.value = false
  }
}

async function handleLogin() {
  await loginFormRef.value.validate()
  loading.value = true
  try {
    await user.login(form)
    ElMessage.success('登录成功')
    router.push(decodeURIComponent(route.query.redirect || '/'))
  } finally {
    loading.value = false
  }
}

loadCaptcha()
</script>
