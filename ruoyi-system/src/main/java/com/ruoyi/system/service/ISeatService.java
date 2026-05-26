package com.ruoyi.system.service;

import java.util.Date;
import java.util.List;
import com.ruoyi.system.domain.Seat;

/**
 * 座位信息Service接口
 *
 * @author ruoyi
 */
public interface ISeatService
{
    /**
     * 查询座位信息
     *
     * @param seatId 座位ID
     * @return 座位信息
     */
    public Seat selectSeatById(Long seatId);

    /**
     * 查询座位信息列表
     *
     * @param seat 座位信息
     * @return 座位信息集合
     */
    public List<Seat> selectSeatList(Seat seat);

    /**
     * 根据学习室ID查询座位列表
     *
     * @param roomId 学习室ID
     * @return 座位信息集合
     */
    public List<Seat> selectSeatsByRoomId(Long roomId);

    /**
     * 查询可用座位列表
     *
     * @param seat 查询条件
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 座位信息集合
     */
    public List<Seat> selectAvailableSeats(Seat seat, Date startTime, Date endTime);

    /**
     * 新增座位
     *
     * @param seat 座位信息
     * @return 结果
     */
    public int insertSeat(Seat seat);

    /**
     * 批量新增座位
     *
     * @param seats 座位信息列表
     * @return 结果
     */
    public int batchInsertSeats(List<Seat> seats);

    /**
     * 修改座位
     *
     * @param seat 座位信息
     * @return 结果
     */
    public int updateSeat(Seat seat);

    /**
     * 更新座位状态
     *
     * @param seat 座位信息
     * @return 结果
     */
    public int updateSeatStatus(Seat seat);

    /**
     * 批量删除座位
     *
     * @param seatIds 需要删除的座位ID
     * @return 结果
     */
    public int deleteSeatByIds(Long[] seatIds);

    /**
     * 批量删除座位（字符串参数）
     *
     * @param ids 需要删除的座位ID字符串
     * @return 结果
     */
    public int deleteSeatByIds(String ids);

    /**
     * 删除座位信息
     *
     * @param seatId 座位ID
     * @return 结果
     */
    public int deleteSeatById(Long seatId);
}
