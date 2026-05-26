package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;
import java.math.BigDecimal;

/**
 * 学习室信息表 sr_study_room
 *
 * @author ruoyi
 */
public class StudyRoom extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 学习室ID */
    private Long roomId;

    /** 学习室编号 */
    private String roomCode;

    /** 学习室名称 */
    private String roomName;

    /** 房间类型（1静音区 2讨论区 3VIP区） */
    private String roomType;

    /** 楼层号 */
    private Integer floorNo;

    /** 面积（平方米） */
    private BigDecimal areaSize;

    /** 最大容纳人数 */
    private Integer maxCapacity;

    /** 开放开始时间 */
    private String openTime;

    /** 开放结束时间 */
    private String closeTime;

    /** 设施配置（JSON格式） */
    private String facilities;

    /** 房间图片 */
    private String roomImage;

    /** 状态（0正常 1维护中 2已关闭） */
    private String status;

    public void setRoomId(Long roomId)
    {
        this.roomId = roomId;
    }

    public Long getRoomId()
    {
        return roomId;
    }

    public void setRoomCode(String roomCode)
    {
        this.roomCode = roomCode;
    }

    public String getRoomCode()
    {
        return roomCode;
    }

    public void setRoomName(String roomName)
    {
        this.roomName = roomName;
    }

    public String getRoomName()
    {
        return roomName;
    }

    public void setRoomType(String roomType)
    {
        this.roomType = roomType;
    }

    public String getRoomType()
    {
        return roomType;
    }

    public void setFloorNo(Integer floorNo)
    {
        this.floorNo = floorNo;
    }

    public Integer getFloorNo()
    {
        return floorNo;
    }

    public void setAreaSize(BigDecimal areaSize)
    {
        this.areaSize = areaSize;
    }

    public BigDecimal getAreaSize()
    {
        return areaSize;
    }

    public void setMaxCapacity(Integer maxCapacity)
    {
        this.maxCapacity = maxCapacity;
    }

    public Integer getMaxCapacity()
    {
        return maxCapacity;
    }

    public void setOpenTime(String openTime)
    {
        this.openTime = openTime;
    }

    public String getOpenTime()
    {
        return openTime;
    }

    public void setCloseTime(String closeTime)
    {
        this.closeTime = closeTime;
    }

    public String getCloseTime()
    {
        return closeTime;
    }

    public void setFacilities(String facilities)
    {
        this.facilities = facilities;
    }

    public String getFacilities()
    {
        return facilities;
    }

    public void setRoomImage(String roomImage)
    {
        this.roomImage = roomImage;
    }

    public String getRoomImage()
    {
        return roomImage;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("roomId", getRoomId())
            .append("roomCode", getRoomCode())
            .append("roomName", getRoomName())
            .append("roomType", getRoomType())
            .append("floorNo", getFloorNo())
            .append("areaSize", getAreaSize())
            .append("maxCapacity", getMaxCapacity())
            .append("openTime", getOpenTime())
            .append("closeTime", getCloseTime())
            .append("facilities", getFacilities())
            .append("roomImage", getRoomImage())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
