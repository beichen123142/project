import request from '@/utils/request'

export function listBusiness(query) {
  return request({
    url: '/business/businesslist',
    method: 'get',
    params: query
  })
}

export function listBusinessOss() {
  return request({
    url: '/business/businessoss',
    method: 'get'
  })
}

export function getBusiness(id) {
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

export function delBusiness(ids) {
  return request({
    url: '/business/' + ids,
    method: 'delete'
  })
}





