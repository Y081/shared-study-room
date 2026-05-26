package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Seat;

/**
 * 座位信息Mapper接口
 *
 * @author ruoyi
 */
public interface SeatMapper
{
    /**
     * 查询座位信息
     *
     * @param seatId 座位ID
     * @return 座位信息
     */
    public Seat selectSeatById(Long seatId);

    /**
     * 根据编号查询座位信息
     *
     * @param seatCode 座位编号
     * @return 座位信息
     */
    public Seat selectSeatByCode(String seatCode);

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
     * 查询可用座位列表（按时间段）
     *
     * @param seat 座位信息（包含时间参数）
     * @return 座位信息集合
     */
    public List<Seat> selectAvailableSeats(Seat seat);

    /**
     * 新增座位
     *
     * @param seat 座位信息
     * @return 结果
     */
    public int insertSeat(Seat seat);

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
     * 删除座位
     *
     * @param seatId 座位ID
     * @return 结果
     */
    public int deleteSeatById(Long seatId);

    /**
     * 批量删除座位
     *
     * @param seatIds 需要删除的座位ID
     * @return 结果
     */
    public int deleteSeatByIds(Long[] seatIds);

    /**
     * 检查座位编号是否唯一
     *
     * @param seatCode 座位编号
     * @return 结果
     */
    public Seat checkSeatCodeUnique(String seatCode);
}
