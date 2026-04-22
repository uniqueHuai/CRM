import { createRouter, createWebHistory } from 'vue-router'
import Layout from '@/layout/index.vue'
import Login from '@/views/login/index.vue'
import Dashboard from '@/views/dashboard/index.vue'
import Profile from '@/views/profile/index.vue'
import NotFound from '@/views/error/404.vue'
import CrmWorkbench from '@/views/crm/workbench/index.vue'
import CrmLeads from '@/views/crm/leads/index.vue'
import CrmCustomers from '@/views/crm/customers/index.vue'
import CrmOpportunities from '@/views/crm/opportunities/index.vue'
import CrmContractTemplates from '@/views/crm/contract-templates/index.vue'
import CrmContracts from '@/views/crm/contracts/index.vue'
import CrmReceivables from '@/views/crm/receivables/index.vue'
import CrmCustomerPool from '@/views/crm/customer-pool/index.vue'
import Placeholder from '@/views/system/placeholder.vue'
import Redirect from '@/views/redirect.vue'

export const constantRoutes = [
  { path: '/login', name: 'Login', component: Login, meta: { title: '登录' }, hidden: true },
  { path: '/redirect/:path(.*)', name: 'Redirect', component: Redirect, hidden: true },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [
      { path: 'dashboard', name: 'Dashboard', component: Dashboard, meta: { title: '工作台', icon: 'DataBoard', affix: true } },
      { path: 'profile', name: 'Profile', component: Profile, meta: { title: '个人中心', icon: 'User' }, hidden: true }
    ]
  }
]

export const crmFallbackRoutes = [
  {
    path: '/crm',
    component: Layout,
    redirect: '/crm/workbench',
    name: 'Crm',
    meta: { title: 'CRM', icon: 'OfficeBuilding' },
    children: [
      { path: 'workbench', name: 'CrmWorkbench', component: CrmWorkbench, meta: { title: 'CRM 工作台', icon: 'DataAnalysis' } },
      { path: 'leads', name: 'CrmLeads', component: CrmLeads, meta: { title: '线索管理', icon: 'Tickets', permissions: ['crm:lead:list'] } },
      { path: 'customers', name: 'CrmCustomers', component: CrmCustomers, meta: { title: '客户管理', icon: 'OfficeBuilding', permissions: ['crm:customer:list'] } },
      { path: 'opportunities', name: 'CrmOpportunities', component: CrmOpportunities, meta: { title: '商机管理', icon: 'Aim', permissions: ['crm:opportunity:list'] } },
      { path: 'contract-templates', name: 'CrmContractTemplates', component: CrmContractTemplates, meta: { title: '合同模板', icon: 'Document', permissions: ['crm:contractTemplate:list'] } },
      { path: 'contracts', name: 'CrmContracts', component: CrmContracts, meta: { title: '合同管理', icon: 'Notebook', permissions: ['crm:contract:list'] } },
      { path: 'receivables', name: 'CrmReceivables', component: CrmReceivables, meta: { title: '应收回款', icon: 'Wallet', permissions: ['crm:receivable:list'] } },
      { path: 'customer-pool', name: 'CrmCustomerPool', component: CrmCustomerPool, meta: { title: '客户公海', icon: 'Promotion', permissions: ['crm:customer:pool'] } }
    ]
  }
]

const componentMap = {
  Layout,
  ParentView: Placeholder,
  InnerLink: Placeholder,
  'crm/workbench/index': CrmWorkbench,
  'crm/leads/index': CrmLeads,
  'crm/customers/index': CrmCustomers,
  'crm/opportunities/index': CrmOpportunities,
  'crm/contract-templates/index': CrmContractTemplates,
  'crm/contracts/index': CrmContracts,
  'crm/receivables/index': CrmReceivables,
  'crm/customer-pool/index': CrmCustomerPool
}

export const router = createRouter({
  history: createWebHistory(),
  routes: constantRoutes.concat([{ path: '/:pathMatch(.*)*', name: 'NotFound', component: NotFound, hidden: true }]),
  scrollBehavior: () => ({ left: 0, top: 0 })
})

const removableRouteNames = new Set()

export function resetRouter() {
  removableRouteNames.forEach((name) => {
    if (router.hasRoute(name)) {
      router.removeRoute(name)
    }
  })
  removableRouteNames.clear()
}

export function addDynamicRoute(route) {
  collectRouteNames(route)
  router.addRoute(route)
}

export function normalizeBackendRoutes(routes = []) {
  return routes.map((route) => normalizeRoute(route)).filter(Boolean)
}

function normalizeRoute(route) {
  if (!route || route.hidden) {
    return null
  }
  const normalized = {
    path: route.path?.startsWith('/') ? route.path : `/${route.path || ''}`,
    name: route.name || route.path?.replace(/[/-](\w)/g, (_, c) => c.toUpperCase()),
    component: resolveComponent(route.component),
    redirect: route.redirect || undefined,
    meta: {
      title: route.meta?.title || route.name || route.path,
      icon: route.meta?.icon || 'Menu',
      permissions: route.meta?.permissions || route.permissions
    },
    children: []
  }
  normalized.children = (route.children || []).map((child) => {
    const item = normalizeRoute(child)
    if (item) {
      item.path = item.path.replace(/^\/+/, '')
    }
    return item
  }).filter(Boolean)
  return normalized
}

function resolveComponent(component) {
  if (!component) return Placeholder
  return componentMap[component] || Placeholder
}

function collectRouteNames(route) {
  if (route.name) {
    removableRouteNames.add(route.name)
  }
  ;(route.children || []).forEach((child) => collectRouteNames(child))
}

export default router
