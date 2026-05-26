import request from '@/utils/request'

// 查询学习室列表
export function listRoom(query) {
  return request({
    url: '/studyroom/room/list',
    method: 'get',
    params: query
  })
}

// 查询学习室详细
export function getRoom(roomId) {
  return request({
    url: '/studyroom/room/' + roomId,
    method: 'get'
  })
}

// 新增学习室
export function addRoom(data) {
  return request({
    url: '/studyroom/room',
    method: 'post',
    data: data
  })
}

// 修改学习室
export function updateRoom(data) {
  return request({
    url: '/studyroom/room',
    method: 'put',
    data: data
  })
}

// 删除学习室
export function delRoom(roomIds) {
  return request({
    url: '/studyroom/room/' + roomIds,
    method: 'delete'
  })
}

// 导出学习室
export function exportRoom(query) {
  return request({
    url: '/studyroom/room/export',
    method: 'post',
    params: query
  })
}

// 获取可用学习室
export function getAvailableRooms() {
  return request({
    url: '/studyroom/room/available',
    method: 'get'
  })
}
