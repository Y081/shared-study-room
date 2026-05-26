package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.CommunityPost;

/**
 * 社区帖子Mapper接口
 *
 * @author ruoyi
 */
public interface CommunityPostMapper
{
    /**
     * 查询社区帖子
     *
     * @param postId 帖子ID
     * @return 社区帖子
     */
    public CommunityPost selectPostById(Long postId);

    /**
     * 查询社区帖子列表
     *
     * @param post 社区帖子
     * @return 社区帖子集合
     */
    public List<CommunityPost> selectPostList(CommunityPost post);

    /**
     * 查询用户的帖子列表
     *
     * @param userId 用户ID
     * @return 帖子集合
     */
    public List<CommunityPost> selectPostsByUserId(Long userId);

    /**
     * 新增社区帖子
     *
     * @param post 社区帖子
     * @return 结果
     */
    public int insertPost(CommunityPost post);

    /**
     * 修改社区帖子
     *
     * @param post 社区帖子
     * @return 结果
     */
    public int updatePost(CommunityPost post);

    /**
     * 增加浏览次数
     *
     * @param postId 帖子ID
     * @return 结果
     */
    public int incrementViewCount(Long postId);

    /**
     * 更新点赞次数
     *
     * @param postId 帖子ID
     * @param increment 增量（1或-1）
     * @return 结果
     */
    public int updateLikeCount(Long postId, int increment);

    /**
     * 更新评论次数
     *
     * @param postId 帖子ID
     * @param increment 增量
     * @return 结果
     */
    public int updateCommentCount(Long postId, int increment);

    /**
     * 删除社区帖子
     *
     * @param postId 帖子ID
     * @return 结果
     */
    public int deletePostById(Long postId);

    /**
     * 批量删除社区帖子
     *
     * @param postIds 需要删除的帖子ID
     * @return 结果
     */
    public int deletePostByIds(Long[] postIds);
}
