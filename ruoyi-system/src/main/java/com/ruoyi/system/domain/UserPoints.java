package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;

/**
 * 用户积分表 sr_user_points
 *
 * @author ruoyi
 */
public class UserPoints extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 积分ID */
    private Long pointsId;

    /** 用户ID */
    private Long userId;

    /** 总积分 */
    private Integer totalPoints;

    /** 可用积分 */
    private Integer availablePoints;

    /** 冻结积分 */
    private Integer frozenPoints;

    /** 用户等级 */
    private Integer userLevel;

    /** 累计打卡天数 */
    private Integer checkinDays;

    /** 连续打卡天数 */
    private Integer continuousDays;

    /** 预约次数 */
    private Integer reservationCount;

    /** 用户名称（关联查询） */
    private String userName;

    public void setPointsId(Long pointsId)
    {
        this.pointsId = pointsId;
    }

    public Long getPointsId()
    {
        return pointsId;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }

    public void setTotalPoints(Integer totalPoints)
    {
        this.totalPoints = totalPoints;
    }

    public Integer getTotalPoints()
    {
        return totalPoints;
    }

    public void setAvailablePoints(Integer availablePoints)
    {
        this.availablePoints = availablePoints;
    }

    public Integer getAvailablePoints()
    {
        return availablePoints;
    }

    public void setFrozenPoints(Integer frozenPoints)
    {
        this.frozenPoints = frozenPoints;
    }

    public Integer getFrozenPoints()
    {
        return frozenPoints;
    }

    public void setUserLevel(Integer userLevel)
    {
        this.userLevel = userLevel;
    }

    public Integer getUserLevel()
    {
        return userLevel;
    }

    public void setCheckinDays(Integer checkinDays)
    {
        this.checkinDays = checkinDays;
    }

    public Integer getCheckinDays()
    {
        return checkinDays;
    }

    public void setContinuousDays(Integer continuousDays)
    {
        this.continuousDays = continuousDays;
    }

    public Integer getContinuousDays()
    {
        return continuousDays;
    }

    public void setReservationCount(Integer reservationCount)
    {
        this.reservationCount = reservationCount;
    }

    public Integer getReservationCount()
    {
        return reservationCount;
    }

    public String getUserName()
    {
        return userName;
    }

    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("pointsId", getPointsId())
            .append("userId", getUserId())
            .append("totalPoints", getTotalPoints())
            .append("availablePoints", getAvailablePoints())
            .append("frozenPoints", getFrozenPoints())
            .append("userLevel", getUserLevel())
            .append("checkinDays", getCheckinDays())
            .append("continuousDays", getContinuousDays())
            .append("reservationCount", getReservationCount())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
