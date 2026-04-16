import request from '@/utils/request'

// 查询新闻列表
export function listNews(query) {
  return request({
    url: 'website/manage/queryNews',
    method: 'get',
    params: query
  })
}

// 根据id查询信息
export function getNews(id) {
  return request({
    url: 'website/manage/queryId/' + id,
    method: 'get'
  })
}

// 新增新闻
export function addNews(data) {
  return request({
    url: 'website/manage/insertNews',
    method: 'post',
    data: data
  })
}

// 修改信息
export function updateNews(data) {
  return request({
    url: 'website/manage',
    method: 'put',
    data: data
  })
}

// 删除信息
export function delNews(id) {
  return request({
    url: 'website/manage/' + id,
    method: 'delete'
  })
}
