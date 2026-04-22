import request from './request'

export function listCrm(resource, params) {
  return request({ url: `/admin/crm/${resource}`, method: 'get', params })
}

export function getCrm(resource, id) {
  return request({ url: `/admin/crm/${resource}/${id}`, method: 'get' })
}

export function addCrm(resource, data) {
  return request({ url: `/admin/crm/${resource}`, method: 'post', data })
}

export function updateCrm(resource, id, data) {
  return request({ url: `/admin/crm/${resource}/${id}`, method: 'put', data })
}

export function actionCrm(resource, id, action, data = {}) {
  return request({ url: `/admin/crm/${resource}/${id}/${action}`, method: 'post', data })
}

export function postCrm(path, data = {}) {
  return request({ url: `/admin/crm/${path}`, method: 'post', data })
}

export function putCrm(path, data = {}) {
  return request({ url: `/admin/crm/${path}`, method: 'put', data })
}

export function getCrmPath(path, params) {
  return request({ url: `/admin/crm/${path}`, method: 'get', params })
}
