import request from '@/utils/request'

export function listContact(query) {
  return request({
    url: '/contact/querycontact',
    method: 'get',
    params: query
  })
}

export function addContact(data) {
  return request({
    url: '/contact/addContact',
    method: 'post',
    data: data
  })
}

export function getContact(id) {
  return request({
    url: '/contact/selectcontactid/' + id,
    method: 'get'
  })
}

export function updateContact(data) {
  return request({
    url: '/contact/updatecontact',
    method: 'post',
    data: data
  })
}

export function delContact(ids) {
  return request({
    url: '/contact/' + ids,
    method: 'delete'
  })
}




