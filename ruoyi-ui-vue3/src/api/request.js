import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getToken, removeToken } from '@/utils/auth'
import { errorCode } from '@/utils/error-code'

let relogin = false

const service = axios.create({
  baseURL: import.meta.env.VITE_APP_BASE_API,
  timeout: 15000
})

service.interceptors.request.use(
  (config) => {
    const token = getToken()
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  (error) => Promise.reject(error)
)

service.interceptors.response.use(
  (response) => {
    const res = response.data
    if (response.config.responseType === 'blob') {
      return res
    }
    const code = res.code || 200
    const msg = res.msg || errorCode[code] || '未知错误'
    if (code === 401) {
      if (!relogin) {
        relogin = true
        ElMessageBox.confirm('登录状态已过期，请重新登录。', '系统提示', {
          confirmButtonText: '重新登录',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          relogin = false
          removeToken()
          window.location.href = '/login'
        }).catch(() => {
          relogin = false
        })
      }
      return Promise.reject(new Error(msg))
    }
    if (code !== 200) {
      ElMessage.error(msg)
      return Promise.reject(new Error(msg))
    }
    return res
  },
  (error) => {
    const status = error.response?.status
    ElMessage.error(errorCode[status] || error.message || '请求失败')
    return Promise.reject(error)
  }
)

export default service
