package com.ruoyi.web.controller.biz;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.excel.ExcelResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.pict.domain.Performance;
import com.ruoyi.pict.domain.vo.PerformanceVo;
import com.ruoyi.pict.service.IPerformanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 【请填写功能名称】
 *
 * @author ruoyi
 * @date 2023-03-28
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/management")
public class PerformanceController extends BaseController {

    private final IPerformanceService iPerformanceManagementService;

    /**
     * 查询【请填写功能名称】列表
     */
    @SaCheckPermission("system:performance:list")
    @GetMapping("/list")
    public TableDataInfo<Performance> list(Performance bo, PageQuery pageQuery) {
        return iPerformanceManagementService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @SaCheckPermission("system:performance:daochu")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(Performance bo, HttpServletResponse response) {
        List<Performance> list = iPerformanceManagementService.queryList(bo);
        ExcelUtil.exportExcel(list, "【请填写功能名称】", Performance.class, response);
    }

    /**
     * 获取【请填写功能名称】详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:performance:query")
    @GetMapping("/{id}")
    public R<Performance> getInfo(@NotNull(message = "主键不能为空")
                                              @PathVariable Long id) {
        return R.ok(iPerformanceManagementService.queryById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @SaCheckPermission("system:performance:add")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody Performance bo) {
        System.out.println("111");
        return toAjax(iPerformanceManagementService.insertByBo(bo));
    }

    /**
     * 修改【请填写功能名称】
     */
    @SaCheckPermission("system:performance:update")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody Performance bo) {
        return toAjax(iPerformanceManagementService.updateByBo(bo));
    }

    /**
     * 删除【请填写功能名称】
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:performance:delete")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iPerformanceManagementService.deleteWithValidByIds(Arrays.asList(ids), true));
    }

    /**
     * 导入数据
     *
     * @param file 导入文件
     */
    @Log(title = "用户信息导入", businessType = BusinessType.IMPORT)
    @SaCheckPermission("system:performance:daoru")
    @PostMapping(value = "/importData", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)

    public R<Void> importData(@RequestPart("file") MultipartFile file) throws Exception {
        ExcelResult<PerformanceVo> excelResult = ExcelUtil.importExcel(file.getInputStream(), PerformanceVo.class, true);
        List<PerformanceVo> volist = excelResult.getList();
        List<Performance> list = BeanUtil.copyToList(volist, Performance.class);
        iPerformanceManagementService.saveBatch(list);
        return R.ok(excelResult.getAnalysis());
    }
    /**
     * 获取导入模板
     */
    @PostMapping("/importTemplate")
    @SaCheckPermission("system:performance:daoru")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil.exportExcel(new ArrayList<>(), "公告模板", PerformanceVo.class, response);
    }
}

