import NProgress from 'nprogress'
import router from '@/router'
import { getToken } from '@/utils/auth'
import { useUserStore } from '@/store/user'

const whiteList = ['/login']

router.beforeEach(async (to, from, next) => {
  NProgress.start()
  document.title = to.meta?.title ? `${to.meta.title} - CRM 后台` : 'CRM 后台'
  const store = useUserStore()
  if (getToken()) {
    if (to.path === '/login') {
      next({ path: '/' })
      return
    }
    if (!store.state.loaded) {
      await store.loadUser()
      await store.loadRoutes()
      next({ ...to, replace: true })
      return
    }
    next()
    return
  }
  if (whiteList.includes(to.path)) {
    next()
    return
  }
  next(`/login?redirect=${encodeURIComponent(to.fullPath)}`)
})

router.afterEach(() => {
  NProgress.done()
})
