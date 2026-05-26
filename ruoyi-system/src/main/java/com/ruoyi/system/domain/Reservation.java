package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;

/**
 * 座位预约记录表 sr_reservation
 *
 * @author ruoyi
 */
public class Reservation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 预约ID */
    private Long reservationId;

    /** 预约编号 */
    private String reservationNo;

    /** 用户ID */
    private Long userId;

    /** 用户姓名 */
    private String userName;

    /** 用户手机号 */
    private String userPhone;

    /** 座位ID */
    private Long seatId;

    /** 座位编号 */
    private String seatCode;

    /** 学习室ID */
    private Long roomId;

    /** 学习室名称 */
    private String roomName;

    /** 预约日期 */
    private Date reservationDate;

    /** 开始时间 */
    private Date startTime;

    /** 结束时间 */
    private Date endTime;

    /** 预约时长（分钟） */
    private Integer duration;

    /** 预约状态（0待签到 1已签到 2已完成 3已取消 4已过期） */
    private String reservationStatus;

    /** 签到时间 */
    private Date checkinTime;

    /** 签退时间 */
    private Date checkoutTime;

    /** 实际使用时长（分钟） */
    private Integer actualDuration;

    /** 取消时间 */
    private Date cancelTime;

    /** 取消原因 */
    private String cancelReason;

    /** 积分变化 */
    private Integer pointsChange;

    /** 座位名称（关联查询） */
    private String seatName;

    public void setReservationId(Long reservationId)
    {
        this.reservationId = reservationId;
    }

    public Long getReservationId()
    {
        return reservationId;
    }

    public void setReservationNo(String reservationNo)
    {
        this.reservationNo = reservationNo;
    }

    public String getReservationNo()
    {
        return reservationNo;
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

    public void setUserPhone(String userPhone)
    {
        this.userPhone = userPhone;
    }

    public String getUserPhone()
    {
        return userPhone;
    }

    public void setSeatId(Long seatId)
    {
        this.seatId = seatId;
    }

    public Long getSeatId()
    {
        return seatId;
    }

    public void setSeatCode(String seatCode)
    {
        this.seatCode = seatCode;
    }

    public String getSeatCode()
    {
        return seatCode;
    }

    public void setRoomId(Long roomId)
    {
        this.roomId = roomId;
    }

    public Long getRoomId()
    {
        return roomId;
    }

    public void setRoomName(String roomName)
    {
        this.roomName = roomName;
    }

    public String getRoomName()
    {
        return roomName;
    }

    public void setReservationDate(Date reservationDate)
    {
        this.reservationDate = reservationDate;
    }

    public Date getReservationDate()
    {
        return reservationDate;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    public Date getStartTime()
    {
        return startTime;
    }

    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
    }

    public Date getEndTime()
    {
        return endTime;
    }

    public void setDuration(Integer duration)
    {
        this.duration = duration;
    }

    public Integer getDuration()
    {
        return duration;
    }

    public void setReservationStatus(String reservationStatus)
    {
        this.reservationStatus = reservationStatus;
    }

    public String getReservationStatus()
    {
        return reservationStatus;
    }

    public void setCheckinTime(Date checkinTime)
    {
        this.checkinTime = checkinTime;
    }

    public Date getCheckinTime()
    {
        return checkinTime;
    }

    public void setCheckoutTime(Date checkoutTime)
    {
        this.checkoutTime = checkoutTime;
    }

    public Date getCheckoutTime()
    {
        return checkoutTime;
    }

    public void setActualDuration(Integer actualDuration)
    {
        this.actualDuration = actualDuration;
    }

    public Integer getActualDuration()
    {
        return actualDuration;
    }

    public void setCancelTime(Date cancelTime)
    {
        this.cancelTime = cancelTime;
    }

    public Date getCancelTime()
    {
        return cancelTime;
    }

    public void setCancelReason(String cancelReason)
    {
        this.cancelReason = cancelReason;
    }

    public String getCancelReason()
    {
        return cancelReason;
    }

    public void setPointsChange(Integer pointsChange)
    {
        this.pointsChange = pointsChange;
    }

    public Integer getPointsChange()
    {
        return pointsChange;
    }

    public String getSeatName()
    {
        return seatName;
    }

    public void setSeatName(String seatName)
    {
        this.seatName = seatName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("reservationId", getReservationId())
            .append("reservationNo", getReservationNo())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("userPhone", getUserPhone())
            .append("seatId", getSeatId())
            .append("seatCode", getSeatCode())
            .append("roomId", getRoomId())
            .append("roomName", getRoomName())
            .append("reservationDate", getReservationDate())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("duration", getDuration())
            .append("reservationStatus", getReservationStatus())
            .append("checkinTime", getCheckinTime())
            .append("checkoutTime", getCheckoutTime())
            .append("actualDuration", getActualDuration())
            .append("cancelTime", getCancelTime())
            .append("cancelReason", getCancelReason())
            .append("pointsChange", getPointsChange())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
