import { reactive, readonly } from 'vue'
import { getInfo, getRouters, login as loginApi, logout as logoutApi } from '@/api/login'
import { getToken, removeToken, setToken } from '@/utils/auth'
import { addDynamicRoute, constantRoutes, crmFallbackRoutes, normalizeBackendRoutes, resetRouter } from '@/router'

const state = reactive({
  token: getToken(),
  name: '',
  avatar: '',
  roles: [],
  permissions: [],
  routes: constantRoutes,
  loaded: false
})

export function useUserStore() {
  async function login(payload) {
    const res = await loginApi(payload)
    const token = res.token || res.data?.access_token || res.data?.token
    if (token) {
      state.token = token
      setToken(token)
    }
    return res
  }

  async function loadUser() {
    const res = await getInfo()
    const user = res.user || res.data?.user || {}
    state.name = user.nickName || user.userName || '后台用户'
    state.avatar = user.avatar || ''
    state.roles = res.roles || res.data?.roles || []
    state.permissions = res.permissions || res.data?.permissions || []
    return res
  }

  async function loadRoutes() {
    let asyncRoutes = []
    try {
      const res = await getRouters()
      asyncRoutes = normalizeBackendRoutes(res.data || [])
    } catch {
      asyncRoutes = crmFallbackRoutes
    }
    if (!asyncRoutes.length) {
      asyncRoutes = crmFallbackRoutes
    }
    resetRouter()
    asyncRoutes.forEach((route) => addDynamicRoute(route))
    state.routes = constantRoutes.concat(asyncRoutes)
    state.loaded = true
    return asyncRoutes
  }

  async function logout() {
    try {
      await logoutApi()
    } finally {
      state.token = ''
      state.loaded = false
      removeToken()
      resetRouter()
    }
  }

  function hasPermission(value) {
    if (!value) return true
    if (state.permissions.includes('*:*:*')) return true
    const values = Array.isArray(value) ? value : [value]
    return values.some((permission) => state.permissions.includes(permission))
  }

  return {
    state: readonly(state),
    login,
    loadUser,
    loadRoutes,
    logout,
    hasPermission
  }
}
