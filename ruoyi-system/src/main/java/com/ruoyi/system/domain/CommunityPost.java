package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 社区帖子表 sr_community_post
 *
 * @author ruoyi
 */
public class CommunityPost extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 帖子ID */
    private Long postId;

    /** 发帖用户ID */
    private Long userId;

    /** 发帖用户昵称 */
    private String userName;

    /** 发帖用户头像 */
    private String userAvatar;

    /** 帖子标题 */
    private String postTitle;

    /** 帖子内容 */
    private String postContent;

    /** 帖子图片（多个用逗号分隔） */
    private String postImages;

    /** 帖子类型（1经验分享 2学习打卡 3问题求助 4资源分享） */
    private String postType;

    /** 是否置顶（0否 1是） */
    private String isTop;

    /** 是否精华（0否 1是） */
    private String isEssence;

    /** 浏览次数 */
    private Integer viewCount;

    /** 点赞次数 */
    private Integer likeCount;

    /** 评论次数 */
    private Integer commentCount;

    /** 状态（0正常 1审核中 2已关闭） */
    private String postStatus;

    /** 当前用户是否点赞（关联查询） */
    private Boolean hasLiked;

    public void setPostId(Long postId)
    {
        this.postId = postId;
    }

    public Long getPostId()
    {
        return postId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getUserName()
    {
        return userName;
    }

    public void setUserAvatar(String userAvatar)
    {
        this.userAvatar = userAvatar;
    }

    public String getUserAvatar()
    {
        return userAvatar;
    }

    public void setPostTitle(String postTitle)
    {
        this.postTitle = postTitle;
    }

    public String getPostTitle()
    {
        return postTitle;
    }

    // 添加title别名的setter，用于JSON反序列化
    public void setTitle(String title)
    {
        this.postTitle = title;
    }

    public String getTitle()
    {
        return postTitle;
    }

    public void setPostContent(String postContent)
    {
        this.postContent = postContent;
    }

    public String getPostContent()
    {
        return postContent;
    }

    public void setPostImages(String postImages)
    {
        this.postImages = postImages;
    }

    public String getPostImages()
    {
        return postImages;
    }

    public void setPostType(String postType)
    {
        this.postType = postType;
    }

    public String getPostType()
    {
        return postType;
    }

    public void setIsTop(String isTop)
    {
        this.isTop = isTop;
    }

    public String getIsTop()
    {
        return isTop;
    }

    public void setIsEssence(String isEssence)
    {
        this.isEssence = isEssence;
    }

    public String getIsEssence()
    {
        return isEssence;
    }

    public void setViewCount(Integer viewCount)
    {
        this.viewCount = viewCount;
    }

    public Integer getViewCount()
    {
        return viewCount;
    }

    public void setLikeCount(Integer likeCount)
    {
        this.likeCount = likeCount;
    }

    public Integer getLikeCount()
    {
        return likeCount;
    }

    public void setCommentCount(Integer commentCount)
    {
        this.commentCount = commentCount;
    }

    public Integer getCommentCount()
    {
        return commentCount;
    }

    public void setPostStatus(String postStatus)
    {
        this.postStatus = postStatus;
    }

    public String getPostStatus()
    {
        return postStatus;
    }

    public Boolean getHasLiked()
    {
        return hasLiked;
    }

    public void setHasLiked(Boolean hasLiked)
    {
        this.hasLiked = hasLiked;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("postId", getPostId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("userAvatar", getUserAvatar())
            .append("postTitle", getPostTitle())
            .append("postContent", getPostContent())
            .append("postImages", getPostImages())
            .append("postType", getPostType())
            .append("isTop", getIsTop())
            .append("isEssence", getIsEssence())
            .append("viewCount", getViewCount())
            .append("likeCount", getLikeCount())
            .append("commentCount", getCommentCount())
            .append("postStatus", getPostStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
