package com.ruoyi.domain;

import java.math.BigDecimal;

/**
 * 统计数据传输对象
 *
 * @author ruoyi
 */
public class StatisticsDTO
{
    /** 今日预约数 */
    private Integer todayReservations;

    /** 今日打卡数 */
    private Integer todayCheckins;

    /** 当前在座人数 */
    private Integer currentUsers;

    /** 总用户数 */
    private Integer totalUsers;

    /** 学习室使用率 */
    private BigDecimal roomUsageRate;

    /** 本周预约数 */
    private Integer weekReservations;

    /** 本月预约数 */
    private Integer monthReservations;

    /** 活跃用户数 */
    private Integer activeUsers;

    // Getters and Setters

    public Integer getTodayReservations() {
        return todayReservations;
    }

    public void setTodayReservations(Integer todayReservations) {
        this.todayReservations = todayReservations;
    }

    public Integer getTodayCheckins() {
        return todayCheckins;
    }

    public void setTodayCheckins(Integer todayCheckins) {
        this.todayCheckins = todayCheckins;
    }

    public Integer getCurrentUsers() {
        return currentUsers;
    }

    public void setCurrentUsers(Integer currentUsers) {
        this.currentUsers = currentUsers;
    }

    public Integer getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(Integer totalUsers) {
        this.totalUsers = totalUsers;
    }

    public BigDecimal getRoomUsageRate() {
        return roomUsageRate;
    }

    public void setRoomUsageRate(BigDecimal roomUsageRate) {
        this.roomUsageRate = roomUsageRate;
    }

    public Integer getWeekReservations() {
        return weekReservations;
    }

    public void setWeekReservations(Integer weekReservations) {
        this.weekReservations = weekReservations;
    }

    public Integer getMonthReservations() {
        return monthReservations;
    }

    public void setMonthReservations(Integer monthReservations) {
        this.monthReservations = monthReservations;
    }

    public Integer getActiveUsers() {
        return activeUsers;
    }

    public void setActiveUsers(Integer activeUsers) {
        this.activeUsers = activeUsers;
    }
}
