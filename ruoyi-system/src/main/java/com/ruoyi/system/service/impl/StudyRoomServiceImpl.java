package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.core.text.Convert;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.StudyRoom;
import com.ruoyi.system.mapper.StudyRoomMapper;
import com.ruoyi.system.service.IStudyRoomService;

/**
 * 学习室信息Service业务层处理
 *
 * @author ruoyi
 */
@Service
public class StudyRoomServiceImpl implements IStudyRoomService
{
    @Autowired
    private StudyRoomMapper studyRoomMapper;

    /**
     * 查询学习室信息
     *
     * @param roomId 学习室ID
     * @return 学习室信息
     */
    @Override
    public StudyRoom selectStudyRoomById(Long roomId)
    {
        return studyRoomMapper.selectStudyRoomById(roomId);
    }

    /**
     * 查询学习室信息列表
     *
     * @param studyRoom 学习室信息
     * @return 学习室信息
     */
    @Override
    public List<StudyRoom> selectStudyRoomList(StudyRoom studyRoom)
    {
        return studyRoomMapper.selectStudyRoomList(studyRoom);
    }

    /**
     * 新增学习室信息
     *
     * @param studyRoom 学习室信息
     * @return 结果
     */
    @Override
    public int insertStudyRoom(StudyRoom studyRoom)
    {
        return studyRoomMapper.insertStudyRoom(studyRoom);
    }

    /**
     * 修改学习室信息
     *
     * @param studyRoom 学习室信息
     * @return 结果
     */
    @Override
    public int updateStudyRoom(StudyRoom studyRoom)
    {
        return studyRoomMapper.updateStudyRoom(studyRoom);
    }

    /**
     * 删除学习室信息对象
     *
     * @param ids 需要删除的学习室ID
     * @return 结果
     */
    @Override
    public int deleteStudyRoomByIds(String ids)
    {
        return studyRoomMapper.deleteStudyRoomByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除学习室信息对象（数组参数）
     *
     * @param roomIds 需要删除的学习室ID数组
     * @return 结果
     */
    @Override
    public int deleteStudyRoomByIds(Long[] roomIds)
    {
        return studyRoomMapper.deleteStudyRoomByIds(roomIds);
    }

    /**
     * 删除学习室信息信息
     *
     * @param roomId 学习室ID
     * @return 结果
     */
    @Override
    public int deleteStudyRoomById(Long roomId)
    {
        return studyRoomMapper.deleteStudyRoomById(roomId);
    }

    /**
     * 检查学习室编号是否唯一
     *
     * @param studyRoom 学习室信息
     * @return 结果
     */
    @Override
    public String checkRoomCodeUnique(StudyRoom studyRoom)
    {
        Long roomId = StringUtils.isNull(studyRoom.getRoomId()) ? -1L : studyRoom.getRoomId();
        StudyRoom info = studyRoomMapper.checkRoomCodeUnique(studyRoom.getRoomCode());
        if (StringUtils.isNotNull(info) && info.getRoomId().longValue() != roomId.longValue())
        {
            return "1";
        }
        return "0";
    }
}
