import request from '@/utils/request'

export function businessList(query) {
  return request({
    url: '/business/businesslist',
    method: 'get',
    params: query
  })
}

export function businessOssList() {
  return request({
    url: '/business/businessoss',
    method: 'get'
  })
}

export function selectBusinessId(id) {
  return request({
    url: '/business/selectbusinessid/' + id,
    method: 'get'
  })
}

export function addBusiness(data) {
  return request({
    url: '/business/addbusiness',
    method: 'post',
    params: {
      icon: data.icon,
      businessName: data.businessName,
      businessEnglish: data.businessEnglish,
      businessIntroduce: data.businessIntroduce
    }
  })
}

export function updateBusiness(data) {
  return request({
    url: '/business/updatebusiness',
    method: 'post',
    params: {
      id: data.id,
      icon: data.icon,
      businessName: data.businessName,
      businessEnglish: data.businessEnglish,
      businessIntroduce: data.businessIntroduce,
      fileSuffix: data.fileSuffix
    }
  })
}

export function delbusiness(ids) {
  return request({
    url: '/business/' + ids,
    method: 'delete'
  })
}





