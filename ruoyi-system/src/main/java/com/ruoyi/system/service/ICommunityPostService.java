package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.CommunityPost;

/**
 * 社区帖子Service接口
 *
 * @author ruoyi
 */
public interface ICommunityPostService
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
     * 批量删除社区帖子
     *
     * @param postIds 需要删除的帖子ID
     * @return 结果
     */
    public int deletePostByIds(Long[] postIds);

    /**
     * 删除社区帖子信息
     *
     * @param postId 帖子ID
     * @return 结果
     */
    public int deletePostById(Long postId);

    /**
     * 增加浏览次数
     *
     * @param postId 帖子ID
     * @return 结果
     */
    public int incrementViewCount(Long postId);

    /**
     * 点赞/取消点赞
     *
     * @param postId 帖子ID
     * @param userId 用户ID
     * @param isLike 是否点赞
     * @return 结果
     */
    public int likePost(Long postId, Long userId, boolean isLike);

    /**
     * 设置置顶
     *
     * @param postId 帖子ID
     * @param isTop 是否置顶
     * @return 结果
     */
    public int setTop(Long postId, String isTop);

    /**
     * 设置精华
     *
     * @param postId 帖子ID
     * @param isEssence 是否精华
     * @return 结果
     */
    public int setEssence(Long postId, String isEssence);
}
