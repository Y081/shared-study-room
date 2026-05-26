package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;

/**
 * 学习打卡表 sr_study_checkin
 *
 * @author ruoyi
 */
public class StudyCheckin extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 打卡ID */
    private Long checkinId;

    /** 用户ID */
    private Long userId;

    /** 用户昵称 */
    private String userName;

    /** 打卡日期 */
    private Date checkinDate;

    /** 打卡时间 */
    private Date checkinTime;

    /** 学习时长（分钟） */
    private Integer studyDuration;

    /** 学习内容 */
    private String studyContent;

    /** 打卡图片 */
    private String checkinImages;

    /** 位置信息 */
    private String locationInfo;

    /** 心情状态（1开心 2平静 3疲惫 4焦虑） */
    private String moodStatus;

    /** 积分奖励 */
    private Integer pointsReward;

    /** 连续天数 */
    private Integer continuousDays;

    /** 用户头像（关联查询） */
    private String userAvatar;

    public void setCheckinId(Long checkinId)
    {
        this.checkinId = checkinId;
    }

    public Long getCheckinId()
    {
        return checkinId;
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

    public void setCheckinDate(Date checkinDate)
    {
        this.checkinDate = checkinDate;
    }

    public Date getCheckinDate()
    {
        return checkinDate;
    }

    public void setCheckinTime(Date checkinTime)
    {
        this.checkinTime = checkinTime;
    }

    public Date getCheckinTime()
    {
        return checkinTime;
    }

    public void setStudyDuration(Integer studyDuration)
    {
        this.studyDuration = studyDuration;
    }

    public Integer getStudyDuration()
    {
        return studyDuration;
    }

    public void setStudyContent(String studyContent)
    {
        this.studyContent = studyContent;
    }

    public String getStudyContent()
    {
        return studyContent;
    }

    public void setCheckinImages(String checkinImages)
    {
        this.checkinImages = checkinImages;
    }

    public String getCheckinImages()
    {
        return checkinImages;
    }

    public void setLocationInfo(String locationInfo)
    {
        this.locationInfo = locationInfo;
    }

    public String getLocationInfo()
    {
        return locationInfo;
    }

    public void setMoodStatus(String moodStatus)
    {
        this.moodStatus = moodStatus;
    }

    public String getMoodStatus()
    {
        return moodStatus;
    }

    public void setPointsReward(Integer pointsReward)
    {
        this.pointsReward = pointsReward;
    }

    public Integer getPointsReward()
    {
        return pointsReward;
    }

    public void setContinuousDays(Integer continuousDays)
    {
        this.continuousDays = continuousDays;
    }

    public Integer getContinuousDays()
    {
        return continuousDays;
    }

    public String getUserAvatar()
    {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar)
    {
        this.userAvatar = userAvatar;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("checkinId", getCheckinId())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("checkinDate", getCheckinDate())
            .append("checkinTime", getCheckinTime())
            .append("studyDuration", getStudyDuration())
            .append("studyContent", getStudyContent())
            .append("checkinImages", getCheckinImages())
            .append("locationInfo", getLocationInfo())
            .append("moodStatus", getMoodStatus())
            .append("pointsReward", getPointsReward())
            .append("continuousDays", getContinuousDays())
            .append("createTime", getCreateTime())
            .toString();
    }
}
