import request from '@/utils/request'

// 查询账单管理列表
export function listBill(query) {
  return request({
    url: '/hotel/bill/list',
    method: 'get',
    params: query
  })
}

// 查询账单管理详细
export function getBill(id) {
  return request({
    url: '/hotel/bill/' + id,
    method: 'get'
  })
}

// 新增账单管理
export function addBill(data) {
  return request({
    url: '/hotel/bill',
    method: 'post',
    data: data
  })
}

// 修改账单管理
export function updateBill(data) {
  return request({
    url: '/hotel/bill',
    method: 'put',
    data: data
  })
}

// 删除账单管理
export function delBill(id) {
  return request({
    url: '/hotel/bill/' + id,
    method: 'delete'
  })
}
