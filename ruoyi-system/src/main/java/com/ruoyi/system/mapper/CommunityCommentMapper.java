package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.CommunityComment;

/**
 * 帖子评论Mapper接口
 *
 * @author ruoyi
 */
public interface CommunityCommentMapper
{
    /**
     * 查询帖子评论
     *
     * @param commentId 评论ID
     * @return 帖子评论
     */
    public CommunityComment selectCommentById(Long commentId);

    /**
     * 查询帖子评论列表
     *
     * @param comment 帖子评论
     * @return 帖子评论集合
     */
    public List<CommunityComment> selectCommentList(CommunityComment comment);

    /**
     * 查询帖子的顶级评论
     *
     * @param postId 帖子ID
     * @return 评论集合
     */
    public List<CommunityComment> selectTopCommentsByPostId(Long postId);

    /**
     * 查询评论的子评论
     *
     * @param parentId 父评论ID
     * @return 评论集合
     */
    public List<CommunityComment> selectChildComments(Long parentId);

    /**
     * 查询帖子的评论总数
     *
     * @param postId 帖子ID
     * @return 评论数量
     */
    public int countCommentsByPostId(Long postId);

    /**
     * 新增帖子评论
     *
     * @param comment 帖子评论
     * @return 结果
     */
    public int insertComment(CommunityComment comment);

    /**
     * 修改帖子评论
     *
     * @param comment 帖子评论
     * @return 结果
     */
    public int updateComment(CommunityComment comment);

    /**
     * 更新点赞次数
     *
     * @param commentId 评论ID
     * @param increment 增量
     * @return 结果
     */
    public int updateLikeCount(Long commentId, int increment);

    /**
     * 删除帖子评论
     *
     * @param commentId 评论ID
     * @return 结果
     */
    public int deleteCommentById(Long commentId);

    /**
     * 批量删除帖子评论
     *
     * @param commentIds 需要删除的评论ID
     * @return 结果
     */
    public int deleteCommentByIds(Long[] commentIds);

    /**
     * 删除帖子的所有评论
     *
     * @param postId 帖子ID
     * @return 结果
     */
    public int deleteCommentsByPostId(Long postId);
}
