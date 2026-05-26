import request from '@/utils/request'

// 查询帖子列表
export function listPost(query) {
  return request({
    url: '/studyroom/post/list',
    method: 'get',
    params: query
  })
}

// 查询我的帖子
export function myPosts(query) {
  return request({
    url: '/studyroom/post/my',
    method: 'get',
    params: query
  })
}

// 查询帖子详细
export function getPost(postId) {
  return request({
    url: '/studyroom/post/' + postId,
    method: 'get'
  })
}

// 新增帖子
export function addPost(data) {
  return request({
    url: '/studyroom/post',
    method: 'post',
    data: data
  })
}

// 修改帖子
export function updatePost(data) {
  return request({
    url: '/studyroom/post',
    method: 'put',
    data: data
  })
}

// 删除帖子
export function delPost(postIds) {
  return request({
    url: '/studyroom/post/' + postIds,
    method: 'delete'
  })
}

// 点赞帖子
export function likePost(postId) {
  return request({
    url: '/studyroom/post/like/' + postId,
    method: 'put'
  })
}

// 取消点赞
export function unlikePost(postId) {
  return request({
    url: '/studyroom/post/unlike/' + postId,
    method: 'put'
  })
}

// 设置置顶
export function setTop(postId, isTop) {
  return request({
    url: '/studyroom/post/top/' + postId,
    method: 'put',
    data: { isTop }
  })
}

// 设置精华
export function setEssence(postId, isEssence) {
  return request({
    url: '/studyroom/post/essence/' + postId,
    method: 'put',
    data: { isEssence }
  })
}
