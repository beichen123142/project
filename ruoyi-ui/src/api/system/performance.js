import request from '@/utils/request'

// 查询【请填写功能名称】列表
export function listManagement(query) {
  return request({
    url: '/system/management/list',
    method: 'get',
    params: query
  })
}

// 查询【请填写功能名称】详细
export function getManagement(id) {
  return request({
    url: '/system/management/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addManagement(data) {
  return request({
    url: '/system/management',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateManagement(data) {
  return request({
    url: '/system/management',
    method: 'put',
    data: data
  })
}

// 删除【请填写功能名称】
export function delManagement(id) {
  return request({
    url: '/system/management/' + id,
    method: 'delete'
  })
}
