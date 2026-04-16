package com.ruoyi.web.controller.biz;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.pict.domain.Announcement;
import com.ruoyi.pict.service.IAnnouncementService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotEmpty;
import java.util.Arrays;

/**
 * 【请填写功能名称】
 *
 * @author ruoyi
 * @date 2023-03-24
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/announcement")
public class AnnouncementController extends BaseController {

    private final IAnnouncementService iSysAnnouncementService;

    /**
     * 查询所有公告列表
     */
    @SaCheckPermission("system:management:list")
    @GetMapping("/list")
    public TableDataInfo<Announcement> list(Announcement bo, PageQuery pageQuery) {
        return iSysAnnouncementService.queryPageList(bo, pageQuery);
    }

    /**
     * 获取【根据id修改】详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:management:query")
    @GetMapping("/{id}")
    public R<Announcement> getInfo(@PathVariable int id) {
        return R.ok(iSysAnnouncementService.queryById(id));
    }
//
    /**
     * 新增【请填写功能名称】
     */
    @SaCheckPermission("system:management:add")
    @Log(title = "【新增公告】", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody Announcement bo) {
        return toAjax(iSysAnnouncementService.insertByBo(bo));
    }
//
    /**
     * 修改【请填写功能名称】
     */
    @SaCheckPermission("system:management:update")
    @Log(title = "【公告修改】", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody Announcement bo) {
        return toAjax(iSysAnnouncementService.updateByBo(bo));
    }
//
    /**
     * 删除
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:management:delete")
    @Log(title = "【删除公告】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iSysAnnouncementService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
