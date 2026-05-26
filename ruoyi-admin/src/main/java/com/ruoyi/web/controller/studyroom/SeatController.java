package com.ruoyi.web.controller.studyroom;

import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.Seat;
import com.ruoyi.system.service.ISeatService;

import javax.servlet.http.HttpServletResponse;

/**
 * 座位管理Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/seat")
public class SeatController extends BaseController
{
    @Autowired
    private ISeatService seatService;

    /**
     * 查询座位列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:seat:list')")
    @GetMapping("/list")
    public TableDataInfo list(Seat seat)
    {
        startPage();
        List<Seat> list = seatService.selectSeatList(seat);
        return getDataTable(list);
    }

    /**
     * 根据学习室ID查询座位列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:seat:list')")
    @GetMapping("/room/{roomId}")
    public AjaxResult listByRoomId(@PathVariable Long roomId)
    {
        Seat query = new Seat();
        query.setRoomId(roomId);
        List<Seat> list = seatService.selectSeatList(query);
        return success(list);
    }

    /**
     * 查询可用座位（按时间段）
     */
    @GetMapping("/available")
    public AjaxResult getAvailableSeats(
            @RequestParam(required = false) Long roomId,
            @RequestParam(required = false) String seatType,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startTime,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endTime)
    {
        Seat query = new Seat();
        query.setRoomId(roomId);
        query.setSeatType(seatType);
        List<Seat> list = seatService.selectAvailableSeats(query, startTime, endTime);
        return success(list);
    }

    /**
     * 导出座位列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:seat:export')")
    @Log(title = "座位管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Seat seat)
    {
        List<Seat> list = seatService.selectSeatList(seat);
        ExcelUtil<Seat> util = new ExcelUtil<Seat>(Seat.class);
        util.exportExcel(response, list, "座位数据");
    }

    /**
     * 获取座位详细信息
     */
    @PreAuthorize("@ss.hasPermi('studyroom:seat:query')")
    @GetMapping(value = "/{seatId}")
    public AjaxResult getInfo(@PathVariable Long seatId)
    {
        return success(seatService.selectSeatById(seatId));
    }

    /**
     * 新增座位
     */
    @PreAuthorize("@ss.hasPermi('studyroom:seat:add')")
    @Log(title = "座位管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody Seat seat)
    {
        seat.setCreateBy(getUsername());
        return toAjax(seatService.insertSeat(seat));
    }

    /**
     * 批量新增座位
     */
    @PreAuthorize("@ss.hasPermi('studyroom:seat:add')")
    @Log(title = "座位管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult batchAdd(@RequestBody List<Seat> seats)
    {
        String username = getUsername();
        for (Seat seat : seats)
        {
            seat.setCreateBy(username);
        }
        int count = seatService.batchInsertSeats(seats);
        return success("成功新增 " + count + " 个座位");
    }

    /**
     * 修改座位
     */
    @PreAuthorize("@ss.hasPermi('studyroom:seat:edit')")
    @Log(title = "座位管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody Seat seat)
    {
        seat.setUpdateBy(getUsername());
        return toAjax(seatService.updateSeat(seat));
    }

    /**
     * 删除座位
     */
    @PreAuthorize("@ss.hasPermi('studyroom:seat:remove')")
    @Log(title = "座位管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{seatIds}")
    public AjaxResult remove(@PathVariable Long[] seatIds)
    {
        return toAjax(seatService.deleteSeatByIds(seatIds));
    }

    /**
     * 更新座位状态
     */
    @PreAuthorize("@ss.hasPermi('studyroom:seat:edit')")
    @Log(title = "座位管理", businessType = BusinessType.UPDATE)
    @PutMapping("/status")
    public AjaxResult updateStatus(@RequestBody Seat seat)
    {
        return toAjax(seatService.updateSeatStatus(seat));
    }
}
