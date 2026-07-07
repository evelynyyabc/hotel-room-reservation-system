import request from '@/utils/request'

// 查询客房信息管理列表
export function listRoom(query) {
  return request({
    url: '/hotel/room/list',
    method: 'get',
    params: query
  })
}

// 查询客房信息管理详细
export function getRoom(id) {
  return request({
    url: '/hotel/room/' + id,
    method: 'get'
  })
}

// 新增客房信息管理
export function addRoom(data) {
  return request({
    url: '/hotel/room',
    method: 'post',
    data: data
  })
}

// 修改客房信息管理
export function updateRoom(data) {
  return request({
    url: '/hotel/room',
    method: 'put',
    data: data
  })
}

// 删除客房信息管理
export function delRoom(id) {
  return request({
    url: '/hotel/room/' + id,
    method: 'delete'
  })
}
