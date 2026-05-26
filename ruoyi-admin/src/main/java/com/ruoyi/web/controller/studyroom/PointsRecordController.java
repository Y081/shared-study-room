package com.ruoyi.web.controller.studyroom;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.PointsRecord;
import com.ruoyi.system.service.IPointsRecordService;

import javax.servlet.http.HttpServletResponse;

/**
 * 积分记录Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/points/record")
public class PointsRecordController extends BaseController
{
    @Autowired
    private IPointsRecordService pointsRecordService;

    /**
     * 查询积分记录列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:list')")
    @GetMapping("/list")
    public TableDataInfo list(PointsRecord pointsRecord)
    {
        startPage();
        List<PointsRecord> list = pointsRecordService.selectPointsRecordList(pointsRecord);
        return getDataTable(list);
    }

    /**
     * 导出积分记录列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:export')")
    @Log(title = "积分记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PointsRecord pointsRecord)
    {
        List<PointsRecord> list = pointsRecordService.selectPointsRecordList(pointsRecord);
        ExcelUtil<PointsRecord> util = new ExcelUtil<PointsRecord>(PointsRecord.class);
        util.exportExcel(response, list, "积分记录数据");
    }

    /**
     * 获取积分记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:query')")
    @GetMapping(value = "/{recordId}")
    public AjaxResult getInfo(@PathVariable("recordId") Long recordId)
    {
        return success(pointsRecordService.selectPointsRecordById(recordId));
    }

    /**
     * 获取我的积分记录
     */
    @GetMapping("/my")
    public AjaxResult getMyRecords()
    {
        Long userId = SecurityUtils.getUserId();
        List<PointsRecord> list = pointsRecordService.selectPointsRecordByUserId(userId);
        return success(list);
    }

    /**
     * 根据用户ID查询积分记录
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:query')")
    @GetMapping("/user/{userId}")
    public AjaxResult getUserRecords(@PathVariable("userId") Long userId)
    {
        List<PointsRecord> list = pointsRecordService.selectPointsRecordByUserId(userId);
        return success(list);
    }

    /**
     * 删除积分记录
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:remove')")
    @Log(title = "积分记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{recordIds}")
    public AjaxResult remove(@PathVariable Long[] recordIds)
    {
        return toAjax(pointsRecordService.deletePointsRecordByIds(recordIds));
    }
}
