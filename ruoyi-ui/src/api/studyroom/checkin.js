import request from '@/utils/request'

// 查询打卡列表
export function listCheckin(query) {
  return request({
    url: '/studyroom/checkin/list',
    method: 'get',
    params: query
  })
}

// 查询我的打卡
export function myCheckins(query) {
  return request({
    url: '/studyroom/checkin/my',
    method: 'get',
    params: query
  })
}

// 查询打卡排行榜
export function getCheckinRanking(limit) {
  return request({
    url: '/studyroom/checkin/ranking',
    method: 'get',
    params: { limit }
  })
}

// 检查今日是否已打卡
export function checkToday() {
  return request({
    url: '/studyroom/checkin/today',
    method: 'get'
  })
}

// 查询打卡详细
export function getCheckin(checkinId) {
  return request({
    url: '/studyroom/checkin/' + checkinId,
    method: 'get'
  })
}

// 今日打卡
export function todayCheckin(data) {
  return request({
    url: '/studyroom/checkin',
    method: 'post',
    params: data
  })
}

// 修改打卡
export function updateCheckin(data) {
  return request({
    url: '/studyroom/checkin',
    method: 'put',
    data: data
  })
}

// 删除打卡
export function delCheckin(checkinIds) {
  return request({
    url: '/studyroom/checkin/' + checkinIds,
    method: 'delete'
  })
}
