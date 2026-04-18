import request from '@/utils/request'

// 查询【】列表
export function listAnnouncement(query) {
  return request({
    url: '/system/announcement/list',
    method: 'get',
    params: query
  })
}

// 查询【请填写功能名称】详细
export function getAnnouncement(id) {
  return request({
    url: '/system/announcement/' + id,
    method: 'get'
  })
}

// 新增【请填写功能名称】
export function addAnnouncement(data) {
  return request({
    url: '/system/announcement',
    method: 'post',
    data: data
  })
}

// 修改【请填写功能名称】
export function updateAnnouncement(data) {
  return request({
    url: '/system/announcement',
    method: 'put',
    data: data
  })
}

// 删除【请填写功能名称】
export function delAnnouncement(id) {
  return request({
    url: '/system/announcement/' + id,
    method: 'delete'
  })
}
