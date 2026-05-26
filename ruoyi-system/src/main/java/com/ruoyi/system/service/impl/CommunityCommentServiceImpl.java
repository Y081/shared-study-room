package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.system.domain.CommunityComment;
import com.ruoyi.system.mapper.CommunityCommentMapper;
import com.ruoyi.system.service.ICommunityCommentService;

/**
 * 帖子评论Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class CommunityCommentServiceImpl implements ICommunityCommentService
{
    @Autowired
    private CommunityCommentMapper communityCommentMapper;

    /**
     * 查询帖子评论
     *
     * @param commentId 评论ID
     * @return 帖子评论
     */
    @Override
    public CommunityComment selectCommentById(Long commentId)
    {
        return communityCommentMapper.selectCommentById(commentId);
    }

    /**
     * 查询帖子评论列表
     *
     * @param comment 帖子评论
     * @return 帖子评论
     */
    @Override
    public List<CommunityComment> selectCommentList(CommunityComment comment)
    {
        return communityCommentMapper.selectCommentList(comment);
    }

    /**
     * 查询帖子的顶级评论（含子评论）
     *
     * @param postId 帖子ID
     * @return 评论集合
     */
    @Override
    public List<CommunityComment> selectTopCommentsByPostId(Long postId)
    {
        List<CommunityComment> topComments = communityCommentMapper.selectTopCommentsByPostId(postId);
        // 为每个顶级评论加载子评论
        for (CommunityComment topComment : topComments)
        {
            List<CommunityComment> childComments = communityCommentMapper.selectChildComments(topComment.getCommentId());
            topComment.setChildren(childComments);
        }
        return topComments;
    }

    /**
     * 新增帖子评论
     *
     * @param comment 帖子评论
     * @return 结果
     */
    @Override
    public int insertComment(CommunityComment comment)
    {
        return communityCommentMapper.insertComment(comment);
    }

    /**
     * 修改帖子评论
     *
     * @param comment 帖子评论
     * @return 结果
     */
    @Override
    public int updateComment(CommunityComment comment)
    {
        return communityCommentMapper.updateComment(comment);
    }

    /**
     * 批量删除帖子评论
     *
     * @param commentIds 需要删除的评论ID
     * @return 结果
     */
    @Override
    public int deleteCommentByIds(Long[] commentIds)
    {
        return communityCommentMapper.deleteCommentByIds(commentIds);
    }

    /**
     * 删除帖子评论信息
     *
     * @param commentId 评论ID
     * @return 结果
     */
    @Override
    public int deleteCommentById(Long commentId)
    {
        return communityCommentMapper.deleteCommentById(commentId);
    }

    /**
     * 点赞评论
     *
     * @param commentId 评论ID
     * @param increment 增量
     * @return 结果
     */
    @Override
    @Transactional
    public int updateLikeCount(Long commentId, int increment)
    {
        return communityCommentMapper.updateLikeCount(commentId, increment);
    }

    /**
     * 查询帖子的评论总数
     *
     * @param postId 帖子ID
     * @return 评论数量
     */
    @Override
    public int countCommentsByPostId(Long postId)
    {
        return communityCommentMapper.countCommentsByPostId(postId);
    }

    /**
     * 删除帖子的所有评论
     *
     * @param postId 帖子ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteCommentsByPostId(Long postId)
    {
        return communityCommentMapper.deleteCommentsByPostId(postId);
    }
}
