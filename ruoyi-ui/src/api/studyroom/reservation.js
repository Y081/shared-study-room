import request from '@/utils/request'

// 查询预约列表
export function listReservation(query) {
  return request({
    url: '/studyroom/reservation/list',
    method: 'get',
    params: query
  })
}

// 查询我的预约
export function myReservations(query) {
  return request({
    url: '/studyroom/reservation/my',
    method: 'get',
    params: query
  })
}

// 查询预约详细
export function getReservation(reservationId) {
  return request({
    url: '/studyroom/reservation/' + reservationId,
    method: 'get'
  })
}

// 新增预约
export function addReservation(data) {
  return request({
    url: '/studyroom/reservation',
    method: 'post',
    params: data
  })
}

// 取消预约
export function cancelReservation(reservationId, cancelReason) {
  return request({
    url: '/studyroom/reservation/cancel/' + reservationId,
    method: 'put',
    data: { cancelReason }
  })
}

// 签到
export function checkinReservation(reservationId) {
  return request({
    url: '/studyroom/reservation/checkin/' + reservationId,
    method: 'put'
  })
}

// 签退
export function checkoutReservation(reservationId) {
  return request({
    url: '/studyroom/reservation/checkout/' + reservationId,
    method: 'put'
  })
}

// 检查座位是否可预约
export function checkAvailable(seatId, startTime, endTime) {
  return request({
    url: '/studyroom/reservation/checkAvailable',
    method: 'get',
    params: { seatId, startTime, endTime }
  })
}

// 删除预约
export function delReservation(reservationIds) {
  return request({
    url: '/studyroom/reservation/' + reservationIds,
    method: 'delete'
  })
}
