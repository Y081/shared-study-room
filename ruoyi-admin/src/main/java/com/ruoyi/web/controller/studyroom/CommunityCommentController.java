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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.CommunityComment;
import com.ruoyi.system.service.ICommunityCommentService;

import javax.servlet.http.HttpServletResponse;

/**
 * 帖子评论管理Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/comment")
public class CommunityCommentController extends BaseController
{
    @Autowired
    private ICommunityCommentService communityCommentService;

    /**
     * 查询帖子评论列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:comment:list')")
    @GetMapping("/list")
    public TableDataInfo list(CommunityComment comment)
    {
        startPage();
        List<CommunityComment> list = communityCommentService.selectCommentList(comment);
        return getDataTable(list);
    }

    /**
     * 导出帖子评论列表
     */
    @PreAuthorize("@ss.hasPermi('studyroom:comment:export')")
    @Log(title = "帖子评论管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CommunityComment comment)
    {
        List<CommunityComment> list = communityCommentService.selectCommentList(comment);
        ExcelUtil<CommunityComment> util = new ExcelUtil<CommunityComment>(CommunityComment.class);
        util.exportExcel(response, list, "帖子评论数据");
    }

    /**
     * 获取帖子评论详细信息
     */
    @PreAuthorize("@ss.hasPermi('studyroom:comment:query')")
    @GetMapping(value = "/{commentId}")
    public AjaxResult getInfo(@PathVariable("commentId") Long commentId)
    {
        return success(communityCommentService.selectCommentById(commentId));
    }

    /**
     * 查询帖子的评论（含子评论）
     */
    @GetMapping("/post/{postId}")
    public AjaxResult getCommentsByPostId(@PathVariable("postId") Long postId)
    {
        List<CommunityComment> list = communityCommentService.selectTopCommentsByPostId(postId);
        return success(list);
    }

    /**
     * 新增帖子评论
     */
    @PreAuthorize("@ss.hasPermi('studyroom:comment:add')")
    @Log(title = "帖子评论管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody CommunityComment comment)
    {
        comment.setUserId(SecurityUtils.getUserId());
        comment.setUserName(SecurityUtils.getUsername());
        return toAjax(communityCommentService.insertComment(comment));
    }

    /**
     * 修改帖子评论
     */
    @PreAuthorize("@ss.hasPermi('studyroom:comment:edit')")
    @Log(title = "帖子评论管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody CommunityComment comment)
    {
        return toAjax(communityCommentService.updateComment(comment));
    }

    /**
     * 点赞评论
     */
    @Log(title = "帖子评论管理", businessType = BusinessType.UPDATE)
    @PutMapping("/like/{commentId}")
    public AjaxResult like(@PathVariable("commentId") Long commentId)
    {
        return toAjax(communityCommentService.updateLikeCount(commentId, 1));
    }

    /**
     * 取消点赞评论
     */
    @Log(title = "帖子评论管理", businessType = BusinessType.UPDATE)
    @PutMapping("/unlike/{commentId}")
    public AjaxResult unlike(@PathVariable("commentId") Long commentId)
    {
        return toAjax(communityCommentService.updateLikeCount(commentId, -1));
    }

    /**
     * 删除帖子评论
     */
    @PreAuthorize("@ss.hasPermi('studyroom:comment:remove')")
    @Log(title = "帖子评论管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{commentIds}")
    public AjaxResult remove(@PathVariable Long[] commentIds)
    {
        return toAjax(communityCommentService.deleteCommentByIds(commentIds));
    }
}
