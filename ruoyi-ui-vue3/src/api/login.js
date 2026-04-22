import request from './request'

export function login(data) {
  return request({
    url: '/auth/login',
    method: 'post',
    data
  })
}

export function logout() {
  return request({
    url: '/auth/logout',
    method: 'delete'
  })
}

export function getInfo() {
  return request({
    url: '/system/user/getInfo',
    method: 'get'
  })
}

export function getRouters() {
  return request({
    url: '/system/menu/getRouters',
    method: 'get'
  })
}

export function getCodeImg() {
  return request({
    url: '/code',
    method: 'get',
    timeout: 20000
  })
}
