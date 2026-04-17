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
import com.ruoyi.common.utils.poi.ExcelUtil;

import com.ruoyi.pict.domain.BiddingInformation;
import com.ruoyi.pict.domain.vo.BiddingInformationVo;

import com.ruoyi.pict.service.IBiddingInformationService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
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
@RequestMapping("/system/biddingInformation")
public class BiddingInformationController extends BaseController {

    private final IBiddingInformationService iBiddingInformationService;

    /**
     * 查询招标信息列表
     */
    @SaCheckPermission("system:biddingInformation:list")
    @GetMapping("/list")
    public TableDataInfo<BiddingInformationVo> list(BiddingInformation bo, PageQuery pageQuery) {
        return iBiddingInformationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出招标信息列表
     */
    @SaCheckPermission("system:biddingInformation:export")
    @Log(title = "招标信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(BiddingInformation bo, HttpServletResponse response) {
        List<BiddingInformationVo> list = iBiddingInformationService.queryList(bo);
        ExcelUtil.exportExcel(list, "招标信息", BiddingInformationVo.class, response);
    }

    /**
     * 获取招标信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:biddingInformation:query")
    @GetMapping("/{id}")
    public R<BiddingInformationVo> getInfo(@NotNull(message = "主键不能为空")
                                              @PathVariable Integer id) {
        return R.ok(iBiddingInformationService.queryById(id));
    }

    /**
     * 新增招标信息
     */
    @SaCheckPermission("system:biddingInformation:add")
    @Log(title = "招标信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody BiddingInformation bo) {
        return toAjax(iBiddingInformationService.insertByBo(bo));
    }

    /**
     * 修改招标信息
     */
    @SaCheckPermission("system:biddingInformation:edit")
    @Log(title = "招标信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody BiddingInformation bo) {
        return toAjax(iBiddingInformationService.updateByBo(bo));
    }

    /**
     * 删除招标信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:biddingInformation:remove")
    @Log(title = "招标信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Integer[] ids) {
        return toAjax(iBiddingInformationService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
