package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.StudyRoom;

/**
 * 学习室信息Service接口
 *
 * @author ruoyi
 */
public interface IStudyRoomService
{
    /**
     * 查询学习室信息
     *
     * @param roomId 学习室ID
     * @return 学习室信息
     */
    public StudyRoom selectStudyRoomById(Long roomId);

    /**
     * 查询学习室信息列表
     *
     * @param studyRoom 学习室信息
     * @return 学习室信息集合
     */
    public List<StudyRoom> selectStudyRoomList(StudyRoom studyRoom);

    /**
     * 新增学习室信息
     *
     * @param studyRoom 学习室信息
     * @return 结果
     */
    public int insertStudyRoom(StudyRoom studyRoom);

    /**
     * 修改学习室信息
     *
     * @param studyRoom 学习室信息
     * @return 结果
     */
    public int updateStudyRoom(StudyRoom studyRoom);

    /**
     * 批量删除学习室信息
     *
     * @param roomIds 需要删除的学习室ID
     * @return 结果
     */
    public int deleteStudyRoomByIds(Long[] roomIds);

    /**
     * 批量删除学习室信息（字符串参数）
     *
     * @param ids 需要删除的学习室ID字符串
     * @return 结果
     */
    public int deleteStudyRoomByIds(String ids);

    /**
     * 删除学习室信息信息
     *
     * @param roomId 学习室ID
     * @return 结果
     */
    public int deleteStudyRoomById(Long roomId);

    /**
     * 检查学习室编号是否唯一
     *
     * @param studyRoom 学习室信息
     * @return 结果
     */
    public String checkRoomCodeUnique(StudyRoom studyRoom);
}
