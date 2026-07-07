import request from '@/utils/request'

// 查询入住登记管理列表
export function listCheckIn(query) {
  return request({
    url: '/hotel/checkIn/list',
    method: 'get',
    params: query
  })
}

// 查询入住登记管理详细
export function getCheckIn(id) {
  return request({
    url: '/hotel/checkIn/' + id,
    method: 'get'
  })
}

// 新增入住登记管理
export function addCheckIn(data) {
  return request({
    url: '/hotel/checkIn',
    method: 'post',
    data: data
  })
}

// 修改入住登记管理
export function updateCheckIn(data) {
  return request({
    url: '/hotel/checkIn',
    method: 'put',
    data: data
  })
}

// 删除入住登记管理
export function delCheckIn(id) {
  return request({
    url: '/hotel/checkIn/' + id,
    method: 'delete'
  })
}

// 退房结算
export function checkoutCheckIn(id, paymentMethod) {
  return request({
    url: '/hotel/workflow/checkIn/' + id + '/checkout',
    method: 'post',
    params: { paymentMethod }
  })
}
