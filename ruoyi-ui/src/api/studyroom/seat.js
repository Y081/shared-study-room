import request from '@/utils/request'

// 查询座位列表
export function listSeat(query) {
  return request({
    url: '/studyroom/seat/list',
    method: 'get',
    params: query
  })
}

// 查询座位详细
export function getSeat(seatId) {
  return request({
    url: '/studyroom/seat/' + seatId,
    method: 'get'
  })
}

// 新增座位
export function addSeat(data) {
  return request({
    url: '/studyroom/seat',
    method: 'post',
    data: data
  })
}

// 批量新增座位
export function batchAddSeats(data) {
  return request({
    url: '/studyroom/seat/batch',
    method: 'post',
    data: data
  })
}

// 修改座位
export function updateSeat(data) {
  return request({
    url: '/studyroom/seat',
    method: 'put',
    data: data
  })
}

// 删除座位
export function delSeat(seatIds) {
  return request({
    url: '/studyroom/seat/' + seatIds,
    method: 'delete'
  })
}

// 导出座位
export function exportSeat(query) {
  return request({
    url: '/studyroom/seat/export',
    method: 'post',
    params: query
  })
}

// 查询可用座位
export function getAvailableSeats(query) {
  return request({
    url: '/studyroom/seat/available',
    method: 'get',
    params: query
  })
}

// 更新座位状态
export function updateSeatStatus(data) {
  return request({
    url: '/studyroom/seat/status',
    method: 'put',
    data: data
  })
}
