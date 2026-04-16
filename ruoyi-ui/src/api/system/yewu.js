import request from '@/utils/request'
import axios from 'axios'

// 查询用户列表
export function businessList(query) {
  return request({
    url: '/business/businesslist',
    method: 'get',
    params: query
  })
}
// 查询图标
export function businessOssList() {
  return request({
    url: '/business/businessoss',
    method: 'get',
  })
}
// 查询需要修改的数据
export function selectBusinessId(id) {
  return request({
    url: '/business/selectbusinessid/' + id,
    method: 'get',
    // params:{
    //   "id": id
    // }
  })
}


// 新增用户
export function addBusiness(data) {
  return request({
    url: '/business/addbusiness',
    method: 'post',
    params: {
      "icon": data.icon,
      "businessName": data.businessName,
      "businessEnglish": data.businessEnglish,
      "businessIntroduce": data.businessIntroduce,
    }
  })
}

// 修改用户
export function updateBusiness(data) {
  return request({
    url: '/business/updatebusiness',
    method: 'post',
    params: {
      "id": data.id,
      "icon": data.icon,
      "businessName": data.businessName,
      "businessEnglish": data.businessEnglish,
      "businessIntroduce": data.businessIntroduce,
      "fileSuffix": data.fileSuffix
    }
  })
}

// 批量删除
export function delbusiness(id) {
    return request({
      url: '/business/' + id,
      method: 'delete'
    })
  }

// 用户状态修改
export function changeUserStatus(userId, status) {
  const data = {
    userId,
    status
  }
  return request({
    url: '/system/user/changeStatus',
    method: 'put',
    data: data
  })
}





