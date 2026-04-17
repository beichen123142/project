import request from '@/utils/request'

// 查询联系方式列表
export function contactList(query) {
  return request({
    url: '/contact/querycontact',
    method: 'get',
    params: query
  })
}

// 新增联系方式
export function addContact(data) {
  return request({
    url: '/contact/addContact',
    method: 'post',
    data: data
  })
}

// 查询需要修改的数据
export function selectContactId(id) {
  return request({
    url: '/contact/selectcontactid/' + id,
    method: 'get'
  })
}

// 修改联系方式
export function updateContact(data) {
  return request({
    url: '/contact/updatecontact',
    method: 'put',
    data: data
  })
}

// 批量删除联系方式
export function delContact(id) {
  return request({
    url: '/contact/' + id,
    method: 'delete'
  })
}

