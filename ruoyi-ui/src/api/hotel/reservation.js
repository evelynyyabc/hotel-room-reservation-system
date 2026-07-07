import request from '@/utils/request'

// 查询客房预订管理列表
export function listReservation(query) {
  return request({
    url: '/hotel/reservation/list',
    method: 'get',
    params: query
  })
}

// 查询客房预订管理详细
export function getReservation(id) {
  return request({
    url: '/hotel/reservation/' + id,
    method: 'get'
  })
}

// 新增客房预订管理
export function addReservation(data) {
  return request({
    url: '/hotel/reservation',
    method: 'post',
    data: data
  })
}

// 修改客房预订管理
export function updateReservation(data) {
  return request({
    url: '/hotel/reservation',
    method: 'put',
    data: data
  })
}

// 删除客房预订管理
export function delReservation(id) {
  return request({
    url: '/hotel/reservation/' + id,
    method: 'delete'
  })
}

// 预订转入住
export function checkInReservation(id, depositAmount) {
  return request({
    url: '/hotel/workflow/reservation/' + id + '/checkIn',
    method: 'post',
    params: { depositAmount }
  })
}
