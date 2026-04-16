import request from '@/utils/request'
import axios from 'axios'

// 查询用户列表
export function contactList() {
  return request({
    url: '/contact/querycontact',
    method: 'get',
  })
}

// 新增用户
export function addContact(data) {
  return request({
    url: '/contact/addContact',
    method: 'post',
    params: {
      "coKey": data.coKey,
      "coValue": data.coValue,
    }
  })
}
// 查询需要修改的数据
export function selectContactId(id) {
    return request({
      url: '/contact/selectcontactid/' + id,
      method: 'get',
      // params:{
      //   "id": id
      // }
    })
  }
  
// 修改用户
export function updateContact(data) {
  return request({
    url: '/contact/updatecontact',
    method: 'post',
    params: {
      "id": data.id,
      "coKey": data.coKey,
      "coValue": data.coValue,
    }
  })
}

// 批量删除
export function delContact(id) {
    return request({
      url: '/contact/' + id,
      method: 'delete'
    })
  }




