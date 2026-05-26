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
import com.ruoyi.system.domain.SeatArea;
import com.ruoyi.system.service.ISeatAreaService;

import javax.servlet.http.HttpServletResponse;

/**
 * 座位区域管理Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/area")
public class SeatAreaController extends BaseController
{
    @Autowired
    private ISeatAreaService seatAreaService;

    /**
     * 查询座位区域列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:area:list')")
    @GetMapping("/list")
    public TableDataInfo list(SeatArea seatArea)
    {
        startPage();
        List<SeatArea> list = seatAreaService.selectSeatAreaList(seatArea);
        return getDataTable(list);
    }

    /**
     * 导出座位区域列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:area:export')")
    @Log(title = "座位区域管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SeatArea seatArea)
    {
        List<SeatArea> list = seatAreaService.selectSeatAreaList(seatArea);
        ExcelUtil<SeatArea> util = new ExcelUtil<SeatArea>(SeatArea.class);
        util.exportExcel(response, list, "座位区域数据");
    }

    /**
     * 获取座位区域详细信息
     */
    @PreAuthorize("@ss.hasPermi('studyroom:area:query')")
    @GetMapping(value = "/{areaId}")
    public AjaxResult getInfo(@PathVariable("areaId") Long areaId)
    {
        return success(seatAreaService.selectSeatAreaById(areaId));
    }

    /**
     * 根据学习室ID查询区域列表
     */
    @GetMapping("/room/{roomId}")
    public AjaxResult getAreasByRoomId(@PathVariable("roomId") Long roomId)
    {
        List<SeatArea> list = seatAreaService.selectAreasByRoomId(roomId);
        return success(list);
    }

    /**
     * 新增座位区域
     */
    @PreAuthorize("@ss.hasPermi('studyroom:area:add')")
    @Log(title = "座位区域管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody SeatArea seatArea)
    {
        if (!seatAreaService.checkAreaCodeUnique(seatArea).equals("0"))
        {
            return error("新增区域'" + seatArea.getAreaName() + "'失败，区域编号已存在");
        }
        seatArea.setCreateBy(getUsername());
        return toAjax(seatAreaService.insertSeatArea(seatArea));
    }

    /**
     * 修改座位区域
     */
    @PreAuthorize("@ss.hasPermi('studyroom:area:edit')")
    @Log(title = "座位区域管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody SeatArea seatArea)
    {
        if (!seatAreaService.checkAreaCodeUnique(seatArea).equals("0"))
        {
            return error("修改区域'" + seatArea.getAreaName() + "'失败，区域编号已存在");
        }
        seatArea.setUpdateBy(getUsername());
        return toAjax(seatAreaService.updateSeatArea(seatArea));
    }

    /**
     * 删除座位区域
     */
    @PreAuthorize("@ss.hasPermi('studyroom:area:remove')")
    @Log(title = "座位区域管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{areaIds}")
    public AjaxResult remove(@PathVariable Long[] areaIds)
    {
        return toAjax(seatAreaService.deleteSeatAreaByIds(areaIds));
    }
}
