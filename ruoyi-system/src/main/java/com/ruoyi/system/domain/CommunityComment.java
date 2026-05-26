package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;
import java.util.List;

/**
 * 帖子评论表 sr_community_comment
 *
 * @author ruoyi
 */
public class CommunityComment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 评论ID */
    private Long commentId;

    /** 帖子ID */
    private Long postId;

    /** 评论用户ID */
    private Long userId;

    /** 评论用户昵称 */
    private String userName;

    /** 评论用户头像 */
    private String userAvatar;

    /** 父评论ID（0为一级评论） */
    private Long parentId;

    /** 被回复用户ID */
    private Long replyUserId;

    /** 被回复用户昵称 */
    private String replyUserName;

    /** 评论内容 */
    private String commentContent;

    /** 点赞次数 */
    private Integer likeCount;

    /** 状态（0正常 1已删除） */
    private String commentStatus;

    /** 子评论列表 */
    private List<CommunityComment> children;

    public void setCommentId(Long commentId)
    {
        this.commentId = commentId;
    }

    public Long getCommentId()
    {
        return commentId;
    }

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

    public void setParentId(Long parentId)
    {
        this.parentId = parentId;
    }

    public Long getParentId()
    {
        return parentId;
    }

    public void setReplyUserId(Long replyUserId)
    {
        this.replyUserId = replyUserId;
    }

    public Long getReplyUserId()
    {
        return replyUserId;
    }

    public void setReplyUserName(String replyUserName)
    {
        this.replyUserName = replyUserName;
    }

    public String getReplyUserName()
    {
        return replyUserName;
    }

    public void setCommentContent(String commentContent)
    {
        this.commentContent = commentContent;
    }

    public String getCommentContent()
    {
        return commentContent;
    }

    public void setLikeCount(Integer likeCount)
    {
        this.likeCount = likeCount;
    }

    public Integer getLikeCount()
    {
        return likeCount;
    }

    public void setCommentStatus(String commentStatus)
    {
        this.commentStatus = commentStatus;
    }

    public String getCommentStatus()
    {
        return commentStatus;
    }

    public List<CommunityComment> getChildren()
    {
        return children;
    }

    public void setChildren(List<CommunityComment> children)
    {
        this.children = children;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("commentId", getCommentId())
            .append("postId", getPostId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("userAvatar", getUserAvatar())
            .append("parentId", getParentId())
            .append("replyUserId", getReplyUserId())
            .append("replyUserName", getReplyUserName())
            .append("commentContent", getCommentContent())
            .append("likeCount", getLikeCount())
            .append("commentStatus", getCommentStatus())
            .append("createTime", getCreateTime())
            .toString();
    }
}
