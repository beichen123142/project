import request from '@/utils/request'

// 查询业务列表
export function businessList(query) {
  return request({
    url: '/business/businesslist',
    method: 'get',
    params: query
  })
}

// 查询图标列表
export function businessOssList() {
  return request({
    url: '/business/businessoss',
    method: 'get'
  })
}

// 查询需要修改的业务数据
export function selectBusinessId(id) {
  return request({
    url: '/business/selectbusinessid/' + id,
    method: 'get'
  })
}

// 新增业务
export function addBusiness(data) {
  return request({
    url: '/business/addbusiness',
    method: 'post',
    data: data
  })
}

// 修改业务
export function updateBusiness(data) {
  return request({
    url: '/business/updatebusiness',
    method: 'put',
    data: data
  })
}

// 批量删除业务
export function delbusiness(id) {
  return request({
    url: '/business/' + id,
    method: 'delete'
  })
}

