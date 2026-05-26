package com.ruoyi.web.controller.studyroom;

import java.util.List;
import java.util.Map;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.UserPoints;
import com.ruoyi.system.service.IUserPointsService;

import javax.servlet.http.HttpServletResponse;

/**
 * 用户积分管理Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/points")
public class UserPointsController extends BaseController
{
    @Autowired
    private IUserPointsService userPointsService;

    /**
     * 查询用户积分列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:list')")
    @GetMapping("/list")
    public TableDataInfo list(UserPoints userPoints)
    {
        startPage();
        List<UserPoints> list = userPointsService.selectUserPointsList(userPoints);
        return getDataTable(list);
    }

    /**
     * 导出用户积分列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:export')")
    @Log(title = "用户积分管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UserPoints userPoints)
    {
        List<UserPoints> list = userPointsService.selectUserPointsList(userPoints);
        ExcelUtil<UserPoints> util = new ExcelUtil<UserPoints>(UserPoints.class);
        util.exportExcel(response, list, "用户积分数据");
    }

    /**
     * 获取用户积分详细信息
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:query')")
    @GetMapping(value = "/{pointsId}")
    public AjaxResult getInfo(@PathVariable("pointsId") Long pointsId)
    {
        return success(userPointsService.selectUserPointsById(pointsId));
    }

    /**
     * 获取我的积分信息
     */
    @GetMapping("/my")
    public AjaxResult getMyPoints()
    {
        Long userId = SecurityUtils.getUserId();
        return success(userPointsService.selectUserPointsByUserId(userId));
    }

    /**
     * 根据用户ID查询积分
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:query')")
    @GetMapping("/user/{userId}")
    public AjaxResult getUserPoints(@PathVariable("userId") Long userId)
    {
        return success(userPointsService.selectUserPointsByUserId(userId));
    }

    /**
     * 获取积分排行榜
     */
    @GetMapping("/ranking")
    public AjaxResult getRanking()
    {
        List<UserPoints> list = userPointsService.selectPointsRanking();
        return success(list);
    }

    /**
     * 新增用户积分
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:add')")
    @Log(title = "用户积分管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody UserPoints userPoints)
    {
        userPoints.setCreateBy(getUsername());
        return toAjax(userPointsService.insertUserPoints(userPoints));
    }

    /**
     * 修改用户积分
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:edit')")
    @Log(title = "用户积分管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody UserPoints userPoints)
    {
        userPoints.setUpdateBy(getUsername());
        return toAjax(userPointsService.updateUserPoints(userPoints));
    }

    /**
     * 增加积分
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:edit')")
    @Log(title = "用户积分管理", businessType = BusinessType.UPDATE)
    @PostMapping("/add")
    public AjaxResult addPoints(@RequestBody Map<String, Object> params)
    {
        Long userId = Long.valueOf(params.get("userId").toString());
        Integer points = Integer.valueOf(params.get("points").toString());
        String reason = params.get("reason") != null ? params.get("reason").toString() : "管理员调整";
        return toAjax(userPointsService.addPoints(userId, points, reason));
    }

    /**
     * 扣除积分
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:edit')")
    @Log(title = "用户积分管理", businessType = BusinessType.UPDATE)
    @PostMapping("/deduct")
    public AjaxResult deductPoints(@RequestBody Map<String, Object> params)
    {
        Long userId = Long.valueOf(params.get("userId").toString());
        Integer points = Integer.valueOf(params.get("points").toString());
        String reason = params.get("reason") != null ? params.get("reason").toString() : "管理员调整";
        return toAjax(userPointsService.deductPoints(userId, points, reason));
    }

    /**
     * 删除用户积分
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:remove')")
    @Log(title = "用户积分管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{pointsIds}")
    public AjaxResult remove(@PathVariable Long[] pointsIds)
    {
        return toAjax(userPointsService.deleteUserPointsByIds(pointsIds));
    }

    /**
     * 同步打卡记录到积分表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:points:edit')")
    @Log(title = "用户积分管理", businessType = BusinessType.UPDATE)
    @PostMapping("/sync")
    public AjaxResult syncCheckinToPoints()
    {
        int checkinCount = userPointsService.syncCheckinToPoints();
        int reservationCount = userPointsService.syncReservationToPoints();
        return success("成功同步 " + checkinCount + " 个用户的打卡数据，" + reservationCount + " 个用户的预约数据");
    }
}
