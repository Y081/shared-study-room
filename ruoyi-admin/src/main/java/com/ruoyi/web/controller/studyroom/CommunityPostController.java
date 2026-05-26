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
import com.ruoyi.system.domain.CommunityPost;
import com.ruoyi.system.service.ICommunityPostService;

import javax.servlet.http.HttpServletResponse;

/**
 * 社区帖子Controller
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/studyroom/post")
public class CommunityPostController extends BaseController
{
    @Autowired
    private ICommunityPostService postService;

    /**
     * 查询帖子列表
     */
    @GetMapping("/list")
    public TableDataInfo list(CommunityPost post)
    {
        startPage();
        List<CommunityPost> list = postService.selectPostList(post);
        return getDataTable(list);
    }

    /**
     * 查询我的帖子
     */
    @GetMapping("/my")
    public TableDataInfo myPosts(CommunityPost post)
    {
        startPage();
        post.setUserId(getUserId());
        List<CommunityPost> list = postService.selectPostList(post);
        return getDataTable(list);
    }

    /**
     * 获取帖子详细信息
     */
    @GetMapping("/{postId}")
    public AjaxResult getInfo(@PathVariable Long postId)
    {
        // 增加浏览次数
        postService.incrementViewCount(postId);
        return success(postService.selectPostById(postId));
    }

    /**
     * 新增帖子
     */
    @Log(title = "社区帖子", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody CommunityPost post)
    {
        post.setUserId(getUserId());
        post.setUserName(getUsername());
        return toAjax(postService.insertPost(post));
    }

    /**
     * 修改帖子
     */
    @PreAuthorize("@ss.hasPermi('studyroom:post:edit')")
    @Log(title = "社区帖子", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody CommunityPost post)
    {
        return toAjax(postService.updatePost(post));
    }

    /**
     * 删除帖子
     */
    @Log(title = "社区帖子", businessType = BusinessType.DELETE)
    @DeleteMapping("/{postIds}")
    public AjaxResult remove(@PathVariable Long[] postIds)
    {
        CommunityPost post = postService.selectPostById(postIds[0]);
        if (post != null && !post.getUserId().equals(getUserId()))
        {
            return error("只能删除自己的帖子");
        }
        return toAjax(postService.deletePostByIds(postIds));
    }

    /**
     * 点赞帖子
     */
    @Log(title = "社区帖子", businessType = BusinessType.UPDATE)
    @PutMapping("/like/{postId}")
    public AjaxResult like(@PathVariable Long postId)
    {
        return toAjax(postService.likePost(postId, getUserId(), true));
    }

    /**
     * 取消点赞
     */
    @Log(title = "社区帖子", businessType = BusinessType.UPDATE)
    @PutMapping("/unlike/{postId}")
    public AjaxResult unlike(@PathVariable Long postId)
    {
        return toAjax(postService.likePost(postId, getUserId(), false));
    }

    /**
     * 设置置顶
     */
    @PreAuthorize("@ss.hasPermi('studyroom:post:edit')")
    @Log(title = "社区帖子", businessType = BusinessType.UPDATE)
    @PutMapping("/top/{postId}")
    public AjaxResult setTop(@PathVariable Long postId, @RequestBody String isTop)
    {
        return toAjax(postService.setTop(postId, isTop));
    }

    /**
     * 设置精华
     */
    @PreAuthorize("@ss.hasPermi('studyroom:post:edit')")
    @Log(title = "社区帖子", businessType = BusinessType.UPDATE)
    @PutMapping("/essence/{postId}")
    public AjaxResult setEssence(@PathVariable Long postId, @RequestBody String isEssence)
    {
        return toAjax(postService.setEssence(postId, isEssence));
    }

    /**
     * 导出帖子
     */
    @PreAuthorize("@ss.hasPermi('studyroom:post:export')")
    @Log(title = "社区帖子", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CommunityPost post)
    {
        List<CommunityPost> list = postService.selectPostList(post);
        ExcelUtil<CommunityPost> util = new ExcelUtil<CommunityPost>(CommunityPost.class);
        util.exportExcel(response, list, "社区帖子数据");
    }
}
