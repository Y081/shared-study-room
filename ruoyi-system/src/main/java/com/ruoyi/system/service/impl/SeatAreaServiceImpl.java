package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.SeatArea;
import com.ruoyi.system.mapper.SeatAreaMapper;
import com.ruoyi.system.service.ISeatAreaService;

/**
 * 座位区域Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class SeatAreaServiceImpl implements ISeatAreaService
{
    @Autowired
    private SeatAreaMapper seatAreaMapper;

    /**
     * 查询座位区域
     *
     * @param areaId 座位区域ID
     * @return 座位区域
     */
    @Override
    public SeatArea selectSeatAreaById(Long areaId)
    {
        return seatAreaMapper.selectSeatAreaById(areaId);
    }

    /**
     * 查询座位区域列表
     *
     * @param seatArea 座位区域
     * @return 座位区域
     */
    @Override
    public List<SeatArea> selectSeatAreaList(SeatArea seatArea)
    {
        return seatAreaMapper.selectSeatAreaList(seatArea);
    }

    /**
     * 根据学习室ID查询区域列表
     *
     * @param roomId 学习室ID
     * @return 座位区域集合
     */
    @Override
    public List<SeatArea> selectAreasByRoomId(Long roomId)
    {
        return seatAreaMapper.selectAreasByRoomId(roomId);
    }

    /**
     * 新增座位区域
     *
     * @param seatArea 座位区域
     * @return 结果
     */
    @Override
    public int insertSeatArea(SeatArea seatArea)
    {
        return seatAreaMapper.insertSeatArea(seatArea);
    }

    /**
     * 修改座位区域
     *
     * @param seatArea 座位区域
     * @return 结果
     */
    @Override
    public int updateSeatArea(SeatArea seatArea)
    {
        return seatAreaMapper.updateSeatArea(seatArea);
    }

    /**
     * 批量删除座位区域
     *
     * @param areaIds 需要删除的座位区域ID
     * @return 结果
     */
    @Override
    public int deleteSeatAreaByIds(Long[] areaIds)
    {
        return seatAreaMapper.deleteSeatAreaByIds(areaIds);
    }

    /**
     * 删除座位区域信息
     *
     * @param areaId 座位区域ID
     * @return 结果
     */
    @Override
    public int deleteSeatAreaById(Long areaId)
    {
        return seatAreaMapper.deleteSeatAreaById(areaId);
    }

    /**
     * 检查区域编号是否唯一
     *
     * @param seatArea 座位区域
     * @return 结果
     */
    @Override
    public String checkAreaCodeUnique(SeatArea seatArea)
    {
        Long areaId = StringUtils.isNull(seatArea.getAreaId()) ? -1L : seatArea.getAreaId();
        SeatArea info = seatAreaMapper.checkAreaCodeUnique(seatArea);
        if (StringUtils.isNotNull(info) && info.getAreaId().longValue() != areaId.longValue())
        {
            return "1";
        }
        return "0";
    }
}
