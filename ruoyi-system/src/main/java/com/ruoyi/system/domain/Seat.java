package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;
import java.util.Date;

/**
 * 座位信息表 sr_seat
 *
 * @author ruoyi
 */
public class Seat extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 座位ID */
    private Long seatId;

    /** 区域ID */
    private Long areaId;

    /** 学习室ID */
    private Long roomId;

    /** 座位编号 */
    private String seatCode;

    /** 座位名称 */
    private String seatName;

    /** 座位类型（1普通座位 2靠窗座位 3角落座位 4VIP座位） */
    private String seatType;

    /** 行号 */
    private Integer rowNo;

    /** 列号 */
    private Integer colNo;

    /** 是否有电源（0否 1是） */
    private String hasPower;

    /** 是否有台灯（0否 1是） */
    private String hasLamp;

    /** 是否有网络（0否 1是） */
    private String hasNetwork;

    /** 座位状态（0空闲 1已预约 2使用中 3维护中） */
    private String seatStatus;

    /** 当前使用用户ID */
    private Long currentUserId;

    /** 最后签到时间 */
    private Date lastCheckinTime;

    /** 签到二维码URL */
    private String qrcodeUrl;

    /** 学习室名称（关联查询） */
    private String roomName;

    /** 区域名称（关联查询） */
    private String areaName;

    /** 当前用户名称（关联查询） */
    private String currentUserName;

    public void setSeatId(Long seatId)
    {
        this.seatId = seatId;
    }

    public Long getSeatId()
    {
        return seatId;
    }

    public void setAreaId(Long areaId)
    {
        this.areaId = areaId;
    }

    public Long getAreaId()
    {
        return areaId;
    }

    public void setRoomId(Long roomId)
    {
        this.roomId = roomId;
    }

    public Long getRoomId()
    {
        return roomId;
    }

    public void setSeatCode(String seatCode)
    {
        this.seatCode = seatCode;
    }

    public String getSeatCode()
    {
        return seatCode;
    }

    public void setSeatName(String seatName)
    {
        this.seatName = seatName;
    }

    public String getSeatName()
    {
        return seatName;
    }

    public void setSeatType(String seatType)
    {
        this.seatType = seatType;
    }

    public String getSeatType()
    {
        return seatType;
    }

    public void setRowNo(Integer rowNo)
    {
        this.rowNo = rowNo;
    }

    public Integer getRowNo()
    {
        return rowNo;
    }

    public void setColNo(Integer colNo)
    {
        this.colNo = colNo;
    }

    public Integer getColNo()
    {
        return colNo;
    }

    public void setHasPower(String hasPower)
    {
        this.hasPower = hasPower;
    }

    public String getHasPower()
    {
        return hasPower;
    }

    public void setHasLamp(String hasLamp)
    {
        this.hasLamp = hasLamp;
    }

    public String getHasLamp()
    {
        return hasLamp;
    }

    public void setHasNetwork(String hasNetwork)
    {
        this.hasNetwork = hasNetwork;
    }

    public String getHasNetwork()
    {
        return hasNetwork;
    }

    public void setSeatStatus(String seatStatus)
    {
        this.seatStatus = seatStatus;
    }

    public String getSeatStatus()
    {
        return seatStatus;
    }

    public void setCurrentUserId(Long currentUserId)
    {
        this.currentUserId = currentUserId;
    }

    public Long getCurrentUserId()
    {
        return currentUserId;
    }

    public void setLastCheckinTime(Date lastCheckinTime)
    {
        this.lastCheckinTime = lastCheckinTime;
    }

    public Date getLastCheckinTime()
    {
        return lastCheckinTime;
    }

    public void setQrcodeUrl(String qrcodeUrl)
    {
        this.qrcodeUrl = qrcodeUrl;
    }

    public String getQrcodeUrl()
    {
        return qrcodeUrl;
    }

    public String getRoomName()
    {
        return roomName;
    }

    public void setRoomName(String roomName)
    {
        this.roomName = roomName;
    }

    public String getAreaName()
    {
        return areaName;
    }

    public void setAreaName(String areaName)
    {
        this.areaName = areaName;
    }

    public String getCurrentUserName()
    {
        return currentUserName;
    }

    public void setCurrentUserName(String currentUserName)
    {
        this.currentUserName = currentUserName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("seatId", getSeatId())
            .append("areaId", getAreaId())
            .append("roomId", getRoomId())
            .append("seatCode", getSeatCode())
            .append("seatName", getSeatName())
            .append("seatType", getSeatType())
            .append("rowNo", getRowNo())
            .append("colNo", getColNo())
            .append("hasPower", getHasPower())
            .append("hasLamp", getHasLamp())
            .append("hasNetwork", getHasNetwork())
            .append("seatStatus", getSeatStatus())
            .append("currentUserId", getCurrentUserId())
            .append("lastCheckinTime", getLastCheckinTime())
            .append("qrcodeUrl", getQrcodeUrl())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
