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
import com.ruoyi.system.domain.ReservationRule;
import com.ruoyi.system.service.IReservationRuleService;

import javax.servlet.http.HttpServletResponse;

/**
 * 预约规则管理Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/rule")
public class ReservationRuleController extends BaseController
{
    @Autowired
    private IReservationRuleService reservationRuleService;

    /**
     * 查询预约规则列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:rule:list')")
    @GetMapping("/list")
    public TableDataInfo list(ReservationRule reservationRule)
    {
        startPage();
        List<ReservationRule> list = reservationRuleService.selectReservationRuleList(reservationRule);
        return getDataTable(list);
    }

    /**
     * 导出预约规则列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:rule:export')")
    @Log(title = "预约规则管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ReservationRule reservationRule)
    {
        List<ReservationRule> list = reservationRuleService.selectReservationRuleList(reservationRule);
        ExcelUtil<ReservationRule> util = new ExcelUtil<ReservationRule>(ReservationRule.class);
        util.exportExcel(response, list, "预约规则数据");
    }

    /**
     * 获取预约规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('studyroom:rule:query')")
    @GetMapping(value = "/{ruleId}")
    public AjaxResult getInfo(@PathVariable("ruleId") Long ruleId)
    {
        return success(reservationRuleService.selectReservationRuleById(ruleId));
    }

    /**
     * 获取当前有效的预约规则
     */
    @GetMapping("/current")
    public AjaxResult getCurrentRule(String ruleType)
    {
        return success(reservationRuleService.selectCurrentRule(ruleType));
    }

    /**
     * 新增预约规则
     */
    @PreAuthorize("@ss.hasPermi('studyroom:rule:add')")
    @Log(title = "预约规则管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody ReservationRule reservationRule)
    {
        reservationRule.setCreateBy(getUsername());
        return toAjax(reservationRuleService.insertReservationRule(reservationRule));
    }

    /**
     * 修改预约规则
     */
    @PreAuthorize("@ss.hasPermi('studyroom:rule:edit')")
    @Log(title = "预约规则管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody ReservationRule reservationRule)
    {
        reservationRule.setUpdateBy(getUsername());
        return toAjax(reservationRuleService.updateReservationRule(reservationRule));
    }

    /**
     * 删除预约规则
     */
    @PreAuthorize("@ss.hasPermi('studyroom:rule:remove')")
    @Log(title = "预约规则管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ruleIds}")
    public AjaxResult remove(@PathVariable Long[] ruleIds)
    {
        return toAjax(reservationRuleService.deleteReservationRuleByIds(ruleIds));
    }
}
