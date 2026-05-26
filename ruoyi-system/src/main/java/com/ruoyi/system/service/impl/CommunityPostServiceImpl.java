package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.domain.CommunityPost;
import com.ruoyi.system.mapper.CommunityPostMapper;
import com.ruoyi.system.service.ICommunityPostService;

/**
 * 社区帖子Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class CommunityPostServiceImpl implements ICommunityPostService
{
    @Autowired
    private CommunityPostMapper postMapper;

    /**
     * 查询社区帖子
     *
     * @param postId 帖子ID
     * @return 社区帖子
     */
    @Override
    public CommunityPost selectPostById(Long postId)
    {
        return postMapper.selectPostById(postId);
    }

    /**
     * 查询社区帖子列表
     *
     * @param post 社区帖子
     * @return 社区帖子
     */
    @Override
    public List<CommunityPost> selectPostList(CommunityPost post)
    {
        return postMapper.selectPostList(post);
    }

    /**
     * 新增社区帖子
     *
     * @param post 社区帖子
     * @return 结果
     */
    @Override
    @Transactional
    public int insertPost(CommunityPost post)
    {
        post.setCreateBy(SecurityUtils.getUsername());
        return postMapper.insertPost(post);
    }

    /**
     * 修改社区帖子
     *
     * @param post 社区帖子
     * @return 结果
     */
    @Override
    public int updatePost(CommunityPost post)
    {
        post.setUpdateBy(SecurityUtils.getUsername());
        return postMapper.updatePost(post);
    }

    /**
     * 批量删除社区帖子
     *
     * @param postIds 需要删除的帖子ID
     * @return 结果
     */
    @Override
    public int deletePostByIds(Long[] postIds)
    {
        return postMapper.deletePostByIds(postIds);
    }

    /**
     * 删除社区帖子信息
     *
     * @param postId 帖子ID
     * @return 结果
     */
    @Override
    public int deletePostById(Long postId)
    {
        return postMapper.deletePostById(postId);
    }

    /**
     * 增加浏览次数
     *
     * @param postId 帖子ID
     * @return 结果
     */
    @Override
    public int incrementViewCount(Long postId)
    {
        return postMapper.incrementViewCount(postId);
    }

    /**
     * 点赞/取消点赞
     *
     * @param postId 帖子ID
     * @param userId 用户ID
     * @param isLike 是否点赞
     * @return 结果
     */
    @Override
    public int likePost(Long postId, Long userId, boolean isLike)
    {
        int increment = isLike ? 1 : -1;
        return postMapper.updateLikeCount(postId, increment);
    }

    /**
     * 设置置顶
     *
     * @param postId 帖子ID
     * @param isTop 是否置顶
     * @return 结果
     */
    @Override
    public int setTop(Long postId, String isTop)
    {
        CommunityPost post = new CommunityPost();
        post.setPostId(postId);
        post.setIsTop(isTop);
        return updatePost(post);
    }

    /**
     * 设置精华
     *
     * @param postId 帖子ID
     * @param isEssence 是否精华
     * @return 结果
     */
    @Override
    public int setEssence(Long postId, String isEssence)
    {
        CommunityPost post = new CommunityPost();
        post.setPostId(postId);
        post.setIsEssence(isEssence);
        return updatePost(post);
    }
}
