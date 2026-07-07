import request from '@/utils/request'

// 查询账单明细管理列表
export function listBillItem(query) {
  return request({
    url: '/hotel/billItem/list',
    method: 'get',
    params: query
  })
}

// 查询账单明细管理详细
export function getBillItem(id) {
  return request({
    url: '/hotel/billItem/' + id,
    method: 'get'
  })
}

// 新增账单明细管理
export function addBillItem(data) {
  return request({
    url: '/hotel/billItem',
    method: 'post',
    data: data
  })
}

// 修改账单明细管理
export function updateBillItem(data) {
  return request({
    url: '/hotel/billItem',
    method: 'put',
    data: data
  })
}

// 删除账单明细管理
export function delBillItem(id) {
  return request({
    url: '/hotel/billItem/' + id,
    method: 'delete'
  })
}
