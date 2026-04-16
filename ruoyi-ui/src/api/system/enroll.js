import request from '@/utils/request'

// 查询【请填写功能名称】列表
export function listEnroll(query) {
  return request({
    url: '/system/enroll/list',
    method: 'get',
    params: query
  })
}

// 查询【请填写功能名称】详细
export function getEnroll(id) {
  return request({
    url: '/system/enroll/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addEnroll(data) {
  return request({
    url: '/system/enroll',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateEnroll(data) {
  return request({
    url: '/system/enroll',
    method: 'put',
    data: data
  })
}

// 删除【请填写功能名称】
export function delEnroll(id) {
  return request({
    url: '/system/enroll/' + id,
    method: 'delete'
  })
}
