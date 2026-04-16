package com.ruoyi.web.controller.biz.enroll;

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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pict.domain.Enroll;
import com.ruoyi.pict.service.IEnrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import java.util.Arrays;
import java.util.List;

/**
 * 【请填写功能名称】
 *
 * @author ruoyi
 * @date 2023-04-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/enroll")
public class EnrollManageController extends BaseController {

    private final IEnrollService iSysEnrollService;

    /**
     * 查询【请填写功能名称】列表
     */
    @SaCheckPermission("system:enroll:list")
    @GetMapping("/list")
    public TableDataInfo<Enroll> list(Enroll bo, PageQuery pageQuery) {
        return iSysEnrollService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @SaCheckPermission("system:enroll:export")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(Enroll bo, HttpServletResponse response) {
        List<Enroll> list = iSysEnrollService.queryList(bo);
        ExcelUtil.exportExcel(list, "【请填写功能名称】", Enroll.class, response);
    }

    /**
     * 获取【请填写功能名称】详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:enroll:query")
    @GetMapping("/{id}")
    public R<Enroll> getInfo(@NotEmpty(message = "主键不能为空")
                                  @PathVariable Integer id) {
        return R.ok(iSysEnrollService.queryById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @SaCheckPermission("system:enroll:add")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody Enroll bo) {
        return toAjax(iSysEnrollService.insertByBo(bo));
    }

    /**
     * 修改【请填写功能名称】
     */
    @SaCheckPermission("system:enroll:edit")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody Enroll bo) {
        return toAjax(iSysEnrollService.updateByBo(bo));
    }

    /**
     * 删除【请填写功能名称】
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:enroll:remove")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Integer[] ids) {
        return toAjax(iSysEnrollService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
