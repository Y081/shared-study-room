import request from '@/utils/request'

// 查询用户积分列表
export function listPoints(query) {
  return request({
    url: '/studyroom/points/list',
    method: 'get',
    params: query
  })
}

// 查询用户积分详细
export function getPoints(pointsId) {
  return request({
    url: '/studyroom/points/' + pointsId,
    method: 'get'
  })
}

// 获取我的积分
export function getMyPoints() {
  return request({
    url: '/studyroom/points/my',
    method: 'get'
  })
}

// 根据用户ID查询积分
export function getUserPoints(userId) {
  return request({
    url: '/studyroom/points/user/' + userId,
    method: 'get'
  })
}

// 获取积分排行榜
export function getPointsRanking() {
  return request({
    url: '/studyroom/points/ranking',
    method: 'get'
  })
}

// 新增用户积分
export function addPoints(data) {
  return request({
    url: '/studyroom/points',
    method: 'post',
    data: data
  })
}

// 修改用户积分
export function updatePoints(data) {
  return request({
    url: '/studyroom/points',
    method: 'put',
    data: data
  })
}

// 删除用户积分
export function delPoints(pointsIds) {
  return request({
    url: '/studyroom/points/' + pointsIds,
    method: 'delete'
  })
}

// 导出用户积分
export function exportPoints(query) {
  return request({
    url: '/studyroom/points/export',
    method: 'post',
    params: query
  })
}

// 增加积分
export function addUserPoints(userId, points, reason) {
  return request({
    url: '/studyroom/points/add',
    method: 'post',
    data: { userId, points, reason }
  })
}

// 扣除积分
export function deductUserPoints(userId, points, reason) {
  return request({
    url: '/studyroom/points/deduct',
    method: 'post',
    data: { userId, points, reason }
  })
}

// 同步打卡数据到积分表
export function syncCheckinToPoints() {
  return request({
    url: '/studyroom/points/sync',
    method: 'post'
  })
}

// 查询积分记录列表
export function listPointsRecords(query) {
  return request({
    url: '/studyroom/points/record/list',
    method: 'get',
    params: query
  })
}

// 获取用户积分记录
export function getUserPointsRecords(userId) {
  return request({
    url: '/studyroom/points/record/user/' + userId,
    method: 'get'
  })
}
