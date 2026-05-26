import request from '@/utils/request'

// 获取统计数据概览
export function getOverview() {
  return request({
    url: '/studyroom/statistics/overview',
    method: 'get'
  })
}

// 获取预约趋势数据
export function getReservationTrend(days) {
  return request({
    url: '/studyroom/statistics/reservation/trend',
    method: 'get',
    params: { days }
  })
}

// 获取打卡趋势数据
export function getCheckinTrend(days) {
  return request({
    url: '/studyroom/statistics/checkin/trend',
    method: 'get',
    params: { days }
  })
}

// 获取学习室预约统计
export function getReservationByRoom() {
  return request({
    url: '/studyroom/statistics/reservation/byroom',
    method: 'get'
  })
}

// 获取时段预约分布
export function getReservationByTime() {
  return request({
    url: '/studyroom/statistics/reservation/bytime',
    method: 'get'
  })
}

// 获取打卡排行榜
export function getCheckinRanking(limit) {
  return request({
    url: '/studyroom/statistics/checkin/ranking',
    method: 'get',
    params: { limit }
  })
}

// 获取积分排行榜
export function getPointsRanking(limit) {
  return request({
    url: '/studyroom/statistics/points/ranking',
    method: 'get',
    params: { limit }
  })
}

// 获取学习室使用率
export function getRoomUsage() {
  return request({
    url: '/studyroom/statistics/room/usage',
    method: 'get'
  })
}
