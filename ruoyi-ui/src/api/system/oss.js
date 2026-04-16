import request from '@/utils/request'

// 查询OSS对象存储列表
export function listOss(query) {
  return request({
    url: '/system/oss/list',
    method: 'get',
    params: query
  })
}

// 查询OSS对象基于id串
export function listByIds(ossId) {
  return request({
    url: '/system/oss/listByIds/' + ossId,
    method: 'get'
  })
}

// 删除OSS对象存储
export function delOss(ossId) {
  return request({
    url: '/system/oss/' + ossId,
    method: 'delete'
  })
}
  // 修改图片的状态
  // export function updateState(id) {
  //   return request({
  //     url: '/system/oss/list',
  //     method: 'get',
  //     params: id
  //   })
  // }
// 图片状态状态修改
export function changePicStatus(ossId, picStatus) {
  return request({
    url: '/system/oss/changeStatus',
    method: 'get',
    params: {
      ossId: ossId,
      picStatus: picStatus
    },
  })

}
// 查看图片状态为0的数据条数
export function selectPic_0() {
  return request({
    url: '/system/oss/selectPic_0',
    method: 'get',
  })

}

