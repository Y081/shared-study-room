import request from '@/utils/request'

// 查询预约规则列表
export function listRule(query) {
  return request({
    url: '/studyroom/rule/list',
    method: 'get',
    params: query
  })
}

// 查询预约规则详细
export function getRule(ruleId) {
  return request({
    url: '/studyroom/rule/' + ruleId,
    method: 'get'
  })
}

// 新增预约规则
export function addRule(data) {
  return request({
    url: '/studyroom/rule',
    method: 'post',
    data: data
  })
}

// 修改预约规则
export function updateRule(data) {
  return request({
    url: '/studyroom/rule',
    method: 'put',
    data: data
  })
}

// 删除预约规则
export function delRule(ruleIds) {
  return request({
    url: '/studyroom/rule/' + ruleIds,
    method: 'delete'
  })
}

// 导出预约规则
export function exportRule(query) {
  return request({
    url: '/studyroom/rule/export',
    method: 'post',
    params: query
  })
}

// 获取当前有效规则
export function getCurrentRule(ruleType) {
  return request({
    url: '/studyroom/rule/current',
    method: 'get',
    params: { ruleType }
  })
}
