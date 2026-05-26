package com.ruoyi.web.controller.studyroom;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.StudyRoom;
import com.ruoyi.system.service.IStudyRoomService;

import javax.servlet.http.HttpServletResponse;

/**
 * 学习室管理Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/room")
public class StudyRoomController extends BaseController
{
    @Autowired
    private IStudyRoomService studyRoomService;

    /**
     * 查询学习室列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:room:list')")
    @GetMapping("/list")
    public TableDataInfo list(StudyRoom studyRoom)
    {
        startPage();
        List<StudyRoom> list = studyRoomService.selectStudyRoomList(studyRoom);
        return getDataTable(list);
    }

    /**
     * 导出学习室列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:room:export')")
    @Log(title = "学习室管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StudyRoom studyRoom)
    {
        List<StudyRoom> list = studyRoomService.selectStudyRoomList(studyRoom);
        ExcelUtil<StudyRoom> util = new ExcelUtil<StudyRoom>(StudyRoom.class);
        util.exportExcel(response, list, "学习室数据");
    }

    /**
     * 获取学习室详细信息
     */
    @PreAuthorize("@ss.hasPermi('studyroom:room:query')")
    @GetMapping(value = "/{roomId}")
    public AjaxResult getInfo(@PathVariable("roomId") Long roomId)
    {
        return success(studyRoomService.selectStudyRoomById(roomId));
    }

    /**
     * 新增学习室
     */
    @PreAuthorize("@ss.hasPermi('studyroom:room:add')")
    @Log(title = "学习室管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody StudyRoom studyRoom)
    {
        if (!studyRoomService.checkRoomCodeUnique(studyRoom).equals("0"))
        {
            return error("新增学习室'" + studyRoom.getRoomName() + "'失败，学习室编号已存在");
        }
        studyRoom.setCreateBy(getUsername());
        return toAjax(studyRoomService.insertStudyRoom(studyRoom));
    }

    /**
     * 修改学习室
     */
    @PreAuthorize("@ss.hasPermi('studyroom:room:edit')")
    @Log(title = "学习室管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody StudyRoom studyRoom)
    {
        studyRoom.setUpdateBy(getUsername());
        return toAjax(studyRoomService.updateStudyRoom(studyRoom));
    }

    /**
     * 删除学习室
     */
    @PreAuthorize("@ss.hasPermi('studyroom:room:remove')")
    @Log(title = "学习室管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{roomIds}")
    public AjaxResult remove(@PathVariable Long[] roomIds)
    {
        return toAjax(studyRoomService.deleteStudyRoomByIds(roomIds));
    }

    /**
     * 获取所有可用学习室（下拉选择）
     */
    @GetMapping("/available")
    public AjaxResult getAvailableRooms()
    {
        StudyRoom query = new StudyRoom();
        query.setStatus("0");
        List<StudyRoom> list = studyRoomService.selectStudyRoomList(query);
        return success(list);
    }
}
