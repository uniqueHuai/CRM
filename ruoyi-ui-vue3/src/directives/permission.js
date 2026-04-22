import { useUserStore } from '@/store/user'

export function installPermissionDirective(app) {
  app.directive('hasPermi', {
    mounted(el, binding) {
      const { hasPermission } = useUserStore()
      if (!hasPermission(binding.value)) {
        el.parentNode?.removeChild(el)
      }
    }
  })
}
