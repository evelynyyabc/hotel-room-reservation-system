import request from '@/utils/request'

// 查询客房类型管理列表
export function listRoomType(query) {
  return request({
    url: '/hotel/roomType/list',
    method: 'get',
    params: query
  })
}

// 查询客房类型管理详细
export function getRoomType(id) {
  return request({
    url: '/hotel/roomType/' + id,
    method: 'get'
  })
}

// 新增客房类型管理
export function addRoomType(data) {
  return request({
    url: '/hotel/roomType',
    method: 'post',
    data: data
  })
}

// 修改客房类型管理
export function updateRoomType(data) {
  return request({
    url: '/hotel/roomType',
    method: 'put',
    data: data
  })
}

// 删除客房类型管理
export function delRoomType(id) {
  return request({
    url: '/hotel/roomType/' + id,
    method: 'delete'
  })
}
