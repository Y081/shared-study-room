package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.domain.PointsRecord;
import com.ruoyi.system.mapper.PointsRecordMapper;
import com.ruoyi.system.service.IPointsRecordService;

/**
 * 积分记录Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class PointsRecordServiceImpl implements IPointsRecordService
{
    @Autowired
    private PointsRecordMapper pointsRecordMapper;

    /**
     * 查询积分记录
     *
     * @param recordId 积分记录ID
     * @return 积分记录
     */
    @Override
    public PointsRecord selectPointsRecordById(Long recordId)
    {
        return pointsRecordMapper.selectPointsRecordById(recordId);
    }

    /**
     * 查询积分记录列表
     *
     * @param pointsRecord 积分记录
     * @return 积分记录
     */
    @Override
    public List<PointsRecord> selectPointsRecordList(PointsRecord pointsRecord)
    {
        return pointsRecordMapper.selectPointsRecordList(pointsRecord);
    }

    /**
     * 查询用户积分记录
     *
     * @param userId 用户ID
     * @return 积分记录集合
     */
    @Override
    public List<PointsRecord> selectPointsRecordByUserId(Long userId)
    {
        return pointsRecordMapper.selectPointsRecordByUserId(userId);
    }

    /**
     * 新增积分记录
     *
     * @param pointsRecord 积分记录
     * @return 结果
     */
    @Override
    public int insertPointsRecord(PointsRecord pointsRecord)
    {
        return pointsRecordMapper.insertPointsRecord(pointsRecord);
    }

    /**
     * 批量删除积分记录
     *
     * @param recordIds 需要删除的积分记录ID
     * @return 结果
     */
    @Override
    public int deletePointsRecordByIds(Long[] recordIds)
    {
        return pointsRecordMapper.deletePointsRecordByIds(recordIds);
    }

    /**
     * 删除积分记录信息
     *
     * @param recordId 积分记录ID
     * @return 结果
     */
    @Override
    public int deletePointsRecordById(Long recordId)
    {
        return pointsRecordMapper.deletePointsRecordById(recordId);
    }
}
