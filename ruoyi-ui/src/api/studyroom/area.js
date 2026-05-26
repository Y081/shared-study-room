import request from '@/utils/request'

// 查询座位区域列表
export function listArea(query) {
  return request({
    url: '/studyroom/area/list',
    method: 'get',
    params: query
  })
}

// 查询座位区域详细
export function getArea(areaId) {
  return request({
    url: '/studyroom/area/' + areaId,
    method: 'get'
  })
}

// 新增座位区域
export function addArea(data) {
  return request({
    url: '/studyroom/area',
    method: 'post',
    data: data
  })
}

// 修改座位区域
export function updateArea(data) {
  return request({
    url: '/studyroom/area',
    method: 'put',
    data: data
  })
}

// 删除座位区域
export function delArea(areaIds) {
  return request({
    url: '/studyroom/area/' + areaIds,
    method: 'delete'
  })
}

// 导出座位区域
export function exportArea(query) {
  return request({
    url: '/studyroom/area/export',
    method: 'post',
    params: query
  })
}

// 根据学习室ID查询区域列表
export function getAreasByRoomId(roomId) {
  return request({
    url: '/studyroom/area/room/' + roomId,
    method: 'get'
  })
}
