package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 座位区域表 sr_seat_area
 *
 * @author ruoyi
 */
public class SeatArea extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 区域ID */
    private Long areaId;

    /** 学习室ID */
    private Long roomId;

    /** 区域编号 */
    private String areaCode;

    /** 区域名称 */
    private String areaName;

    /** 行数 */
    private Integer rowCount;

    /** 列数 */
    private Integer colCount;

    /** 座位数量 */
    private Integer seatCount;

    /** X坐标位置 */
    private Integer positionX;

    /** Y坐标位置 */
    private Integer positionY;

    /** 状态（0正常 1停用） */
    private String status;

    /** 学习室名称（关联查询） */
    private String roomName;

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

    public void setAreaCode(String areaCode)
    {
        this.areaCode = areaCode;
    }

    public String getAreaCode()
    {
        return areaCode;
    }

    public void setAreaName(String areaName)
    {
        this.areaName = areaName;
    }

    public String getAreaName()
    {
        return areaName;
    }

    public void setRowCount(Integer rowCount)
    {
        this.rowCount = rowCount;
    }

    public Integer getRowCount()
    {
        return rowCount;
    }

    public void setColCount(Integer colCount)
    {
        this.colCount = colCount;
    }

    public Integer getColCount()
    {
        return colCount;
    }

    public void setSeatCount(Integer seatCount)
    {
        this.seatCount = seatCount;
    }

    public Integer getSeatCount()
    {
        return seatCount;
    }

    public void setPositionX(Integer positionX)
    {
        this.positionX = positionX;
    }

    public Integer getPositionX()
    {
        return positionX;
    }

    public void setPositionY(Integer positionY)
    {
        this.positionY = positionY;
    }

    public Integer getPositionY()
    {
        return positionY;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    public String getRoomName()
    {
        return roomName;
    }

    public void setRoomName(String roomName)
    {
        this.roomName = roomName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("areaId", getAreaId())
            .append("roomId", getRoomId())
            .append("areaCode", getAreaCode())
            .append("areaName", getAreaName())
            .append("rowCount", getRowCount())
            .append("colCount", getColCount())
            .append("seatCount", getSeatCount())
            .append("positionX", getPositionX())
            .append("positionY", getPositionY())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
