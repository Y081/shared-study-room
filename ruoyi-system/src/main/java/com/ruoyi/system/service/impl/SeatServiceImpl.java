package com.ruoyi.system.service.impl;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.system.domain.Seat;
import com.ruoyi.system.mapper.SeatMapper;
import com.ruoyi.system.service.ISeatService;

/**
 * 座位信息Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class SeatServiceImpl implements ISeatService
{
    @Autowired
    private SeatMapper seatMapper;

    /**
     * 查询座位信息
     *
     * @param seatId 座位ID
     * @return 座位信息
     */
    @Override
    public Seat selectSeatById(Long seatId)
    {
        return seatMapper.selectSeatById(seatId);
    }

    /**
     * 查询座位信息列表
     *
     * @param seat 座位信息
     * @return 座位信息
     */
    @Override
    public List<Seat> selectSeatList(Seat seat)
    {
        return seatMapper.selectSeatList(seat);
    }

    /**
     * 根据学习室ID查询座位列表
     *
     * @param roomId 学习室ID
     * @return 座位信息集合
     */
    @Override
    public List<Seat> selectSeatsByRoomId(Long roomId)
    {
        return seatMapper.selectSeatsByRoomId(roomId);
    }

    /**
     * 查询可用座位列表
     *
     * @param seat 查询条件
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 座位信息集合
     */
    @Override
    public List<Seat> selectAvailableSeats(Seat seat, Date startTime, Date endTime)
    {
        // 如果没有指定时间，查询当前空闲座位
        List<Seat> seats = seatMapper.selectAvailableSeats(seat);

        // TODO: 如果指定了时间，需要进一步过滤出该时间段未被预约的座位

        return seats;
    }

    /**
     * 新增座位
     *
     * @param seat 座位信息
     * @return 结果
     */
    @Override
    public int insertSeat(Seat seat)
    {
        return seatMapper.insertSeat(seat);
    }

    /**
     * 批量新增座位
     *
     * @param seats 座位信息列表
     * @return 结果
     */
    @Override
    public int batchInsertSeats(List<Seat> seats)
    {
        int count = 0;
        for (Seat seat : seats)
        {
            count += seatMapper.insertSeat(seat);
        }
        return count;
    }

    /**
     * 修改座位
     *
     * @param seat 座位信息
     * @return 结果
     */
    @Override
    public int updateSeat(Seat seat)
    {
        return seatMapper.updateSeat(seat);
    }

    /**
     * 更新座位状态
     *
     * @param seat 座位信息
     * @return 结果
     */
    @Override
    public int updateSeatStatus(Seat seat)
    {
        return seatMapper.updateSeatStatus(seat);
    }

    /**
     * 删除座位对象
     *
     * @param ids 需要删除的座位ID
     * @return 结果
     */
    @Override
    public int deleteSeatByIds(String ids)
    {
        return seatMapper.deleteSeatByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除座位对象（数组参数）
     *
     * @param seatIds 需要删除的座位ID数组
     * @return 结果
     */
    @Override
    public int deleteSeatByIds(Long[] seatIds)
    {
        return seatMapper.deleteSeatByIds(seatIds);
    }

    /**
     * 删除座位信息
     *
     * @param seatId 座位ID
     * @return 结果
     */
    @Override
    public int deleteSeatById(Long seatId)
    {
        return seatMapper.deleteSeatById(seatId);
    }
}
