import request from '@/utils/request'

// 查询演示-Coze云端AI智能体项目列表
export function listAgent(query) {
  return request({
    url: '/demo/agent/list',
    method: 'get',
    params: query
  })
}

// 查询演示-Coze云端AI智能体项目详细
export function getAgent(agentId) {
  return request({
    url: '/demo/agent/' + agentId,
    method: 'get'
  })
}

// 新增演示-Coze云端AI智能体项目
export function addAgent(data) {
  return request({
    url: '/demo/agent',
    method: 'post',
    data: data
  })
}

// 修改演示-Coze云端AI智能体项目
export function updateAgent(data) {
  return request({
    url: '/demo/agent',
    method: 'put',
    data: data
  })
}

// 删除演示-Coze云端AI智能体项目
export function delAgent(agentId) {
  return request({
    url: '/demo/agent/' + agentId,
    method: 'delete'
  })
}
