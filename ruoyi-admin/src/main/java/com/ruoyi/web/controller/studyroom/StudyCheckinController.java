package com.ruoyi.web.controller.studyroom;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.StudyCheckin;
import com.ruoyi.system.service.IStudyCheckinService;

import javax.servlet.http.HttpServletResponse;

/**
 * 学习打卡Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/checkin")
public class StudyCheckinController extends BaseController
{
    @Autowired
    private IStudyCheckinService checkinService;

    /**
     * 查询打卡列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:checkin:list')")
    @GetMapping("/list")
    public TableDataInfo list(StudyCheckin checkin)
    {
        startPage();
        List<StudyCheckin> list = checkinService.selectCheckinList(checkin);
        return getDataTable(list);
    }

    /**
     * 查询我的打卡记录
     */
    @GetMapping("/my")
    public TableDataInfo myCheckins(StudyCheckin checkin)
    {
        startPage();
        checkin.setUserId(getUserId());
        List<StudyCheckin> list = checkinService.selectCheckinList(checkin);
        return getDataTable(list);
    }

    /**
     * 查询打卡排行榜
     */
    @GetMapping("/ranking")
    public AjaxResult ranking(@RequestParam(defaultValue = "10") int limit)
    {
        List<StudyCheckin> list = checkinService.selectCheckinRanking(limit);
        return success(list);
    }

    /**
     * 检查今日是否已打卡
     */
    @GetMapping("/today")
    public AjaxResult checkToday()
    {
        boolean hasCheckin = checkinService.hasTodayCheckin(getUserId());
        int continuousDays = checkinService.getContinuousDays(getUserId());
        int totalDays = checkinService.getTotalCheckinDays(getUserId());

        Map<String, Object> data = new HashMap<>();
        data.put("checked", hasCheckin);
        data.put("continuousDays", continuousDays);
        data.put("totalDays", totalDays);

        return success(data);
    }

    /**
     * 获取打卡详细信息
     */
    @PreAuthorize("@ss.hasPermi('studyroom:checkin:query')")
    @GetMapping(value = "/{checkinId}")
    public AjaxResult getInfo(@PathVariable Long checkinId)
    {
        return success(checkinService.selectCheckinById(checkinId));
    }

    /**
     * 今日打卡
     */
    @Log(title = "学习打卡", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult checkin(@RequestParam(required = false) String studyContent,
                              @RequestParam(required = false, defaultValue = "0") Integer studyDuration)
    {
        // 检查今日是否已打卡
        if (checkinService.hasTodayCheckin(getUserId()))
        {
            return error("今日已打卡，请明天再来");
        }

        StudyCheckin checkin = checkinService.todayCheckin(getUserId(), studyContent, studyDuration);
        return success(checkin);
    }

    /**
     * 修改打卡
     */
    @PreAuthorize("@ss.hasPermi('studyroom:checkin:edit')")
    @Log(title = "学习打卡", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StudyCheckin checkin)
    {
        return toAjax(checkinService.updateCheckin(checkin));
    }

    /**
     * 删除打卡
     */
    @PreAuthorize("@ss.hasPermi('studyroom:checkin:remove')")
    @Log(title = "学习打卡", businessType = BusinessType.DELETE)
    @DeleteMapping("/{checkinIds}")
    public AjaxResult remove(@PathVariable Long[] checkinIds)
    {
        return toAjax(checkinService.deleteCheckinByIds(checkinIds));
    }

    /**
     * 导出打卡数据
     */
    @PreAuthorize("@ss.hasPermi('studyroom:checkin:export')")
    @Log(title = "学习打卡", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StudyCheckin checkin)
    {
        List<StudyCheckin> list = checkinService.selectCheckinList(checkin);
        ExcelUtil<StudyCheckin> util = new ExcelUtil<StudyCheckin>(StudyCheckin.class);
        util.exportExcel(response, list, "学习打卡数据");
    }
}
