import request from '@/utils/request'

export function listCleaningTask(query) {
  return request({
    url: '/hotel/cleaningTask/list',
    method: 'get',
    params: query
  })
}

export function getCleaningTask(id) {
  return request({
    url: '/hotel/cleaningTask/' + id,
    method: 'get'
  })
}

export function addCleaningTask(data) {
  return request({
    url: '/hotel/cleaningTask',
    method: 'post',
    data: data
  })
}

export function updateCleaningTask(data) {
  return request({
    url: '/hotel/cleaningTask',
    method: 'put',
    data: data
  })
}

export function delCleaningTask(id) {
  return request({
    url: '/hotel/cleaningTask/' + id,
    method: 'delete'
  })
}

export function startCleaningTask(id) {
  return request({
    url: '/hotel/cleaningTask/' + id + '/start',
    method: 'post'
  })
}

export function completeCleaningTask(id) {
  return request({
    url: '/hotel/cleaningTask/' + id + '/complete',
    method: 'post'
  })
}

export function approveCleaningTask(id) {
  return request({
    url: '/hotel/cleaningTask/' + id + '/approve',
    method: 'post'
  })
}

export function rejectCleaningTask(id, rejectReason) {
  return request({
    url: '/hotel/cleaningTask/' + id + '/reject',
    method: 'post',
    params: { rejectReason }
  })
}
