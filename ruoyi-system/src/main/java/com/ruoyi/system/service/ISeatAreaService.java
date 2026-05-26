package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SeatArea;

/**
 * 座位区域Service接口
 *
 * @author ruoyi
 */
public interface ISeatAreaService
{
    /**
     * 查询座位区域
     *
     * @param areaId 座位区域ID
     * @return 座位区域
     */
    public SeatArea selectSeatAreaById(Long areaId);

    /**
     * 查询座位区域列表
     *
     * @param seatArea 座位区域
     * @return 座位区域集合
     */
    public List<SeatArea> selectSeatAreaList(SeatArea seatArea);

    /**
     * 根据学习室ID查询区域列表
     *
     * @param roomId 学习室ID
     * @return 座位区域集合
     */
    public List<SeatArea> selectAreasByRoomId(Long roomId);

    /**
     * 新增座位区域
     *
     * @param seatArea 座位区域
     * @return 结果
     */
    public int insertSeatArea(SeatArea seatArea);

    /**
     * 修改座位区域
     *
     * @param seatArea 座位区域
     * @return 结果
     */
    public int updateSeatArea(SeatArea seatArea);

    /**
     * 批量删除座位区域
     *
     * @param areaIds 需要删除的座位区域ID
     * @return 结果
     */
    public int deleteSeatAreaByIds(Long[] areaIds);

    /**
     * 删除座位区域信息
     *
     * @param areaId 座位区域ID
     * @return 结果
     */
    public int deleteSeatAreaById(Long areaId);

    /**
     * 检查区域编号是否唯一
     *
     * @param seatArea 座位区域
     * @return 结果
     */
    public String checkAreaCodeUnique(SeatArea seatArea);
}
