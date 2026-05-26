import request from '@/utils/request'

// 查询帖子评论列表
export function listComment(query) {
  return request({
    url: '/studyroom/comment/list',
    method: 'get',
    params: query
  })
}

// 查询帖子评论详细
export function getComment(commentId) {
  return request({
    url: '/studyroom/comment/' + commentId,
    method: 'get'
  })
}

// 查询帖子的评论（含子评论）
export function getCommentsByPostId(postId) {
  return request({
    url: '/studyroom/comment/post/' + postId,
    method: 'get'
  })
}

// 新增帖子评论
export function addComment(data) {
  return request({
    url: '/studyroom/comment',
    method: 'post',
    data: data
  })
}

// 修改帖子评论
export function updateComment(data) {
  return request({
    url: '/studyroom/comment',
    method: 'put',
    data: data
  })
}

// 删除帖子评论
export function delComment(commentIds) {
  return request({
    url: '/studyroom/comment/' + commentIds,
    method: 'delete'
  })
}

// 点赞评论
export function likeComment(commentId) {
  return request({
    url: '/studyroom/comment/like/' + commentId,
    method: 'put'
  })
}

// 取消点赞评论
export function unlikeComment(commentId) {
  return request({
    url: '/studyroom/comment/unlike/' + commentId,
    method: 'put'
  })
}

// 导出帖子评论
export function exportComment(query) {
  return request({
    url: '/studyroom/comment/export',
    method: 'post',
    params: query
  })
}
