package com.ruoyi.web.controller.biz;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.pict.domain.Business;
import com.ruoyi.pict.domain.BusinessOss;
import com.ruoyi.pict.service.IBusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/business")
public class BusinessController extends BaseController {
/**
 * @Version：1.0.0
 * @Description：业务管理控制器
 * @Author：1447035986@qq.com
 * @Date：2023-06-30 15:32
 */
    private final IBusinessService iBusinessService;

    /**
     * 查询业务列表
     */
    @SaCheckPermission("business:list")
    @GetMapping("/businesslist")
    public TableDataInfo<Business> queryBusiness(Business bu, PageQuery pageQuery){
        return iBusinessService.queryBusiness(bu, pageQuery);
    }

    /**
     * 批量删除业务
     *
     * @param ids 主键串
     */
    @SaCheckPermission("business:delete")
    @Log(title = "业务管理", businessType = BusinessType.DELETE)
    @DeleteMapping ("/{ids}")
    public R<Void> deIdBusiness(@PathVariable Long[] ids){
        return toAjax(iBusinessService.deIdBusiness(List.of(ids), true));
    }

    /**
     * 查询图标路径
     */
    @SaCheckPermission("business:list")
    @GetMapping("/businessoss")
    public R<List<BusinessOss>> queryBusinessOss(){
        return R.ok(iBusinessService.queryBusinessOss());
    }

    /**
     * 新增业务
     */
    @SaCheckPermission("business:add")
    @Log(title = "业务管理", businessType = BusinessType.INSERT)
    @RepeatSubmit
    @PostMapping("/addbusiness")
    public R<Void> addBusiness(@RequestBody Business business){
        business.setCreateDate(DateUtils.getTime());
        return toAjax(iBusinessService.addBusiness(business));
    }

    /**
     * 修改业务
     */
    @SaCheckPermission("business:edit")
    @Log(title = "业务管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping("/updatebusiness")
    public R<Void> updateBusiness(@RequestBody Business business){
        return toAjax(iBusinessService.updateBusiness(business));
    }

    /**
     * 获取业务详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("business:query")
    @GetMapping("/selectbusinessid/{id}")
    public R<Business> selectBusinessId(@PathVariable long id){
        return R.ok(iBusinessService.selectBusinessId(id));
    }

    /**
     * 上传图标到OSS
     */
    @SaCheckPermission("business:add")
    @Log(title = "业务管理", businessType = BusinessType.INSERT)
    @PostMapping(value = "/upbusiness", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<Map<String, String>> upload(@RequestPart("file") MultipartFile file) {
        if (ObjectUtil.isNull(file)) {
            throw new ServiceException("上传文件不能为空");
        }
        BusinessOss oss = iBusinessService.upBusiness(file);
        Map<String, String> map = new HashMap<>(3);
        map.put("url", oss.getIconUrl());
        map.put("fileName", oss.getIconName());
        map.put("ossId", String.valueOf(oss.getId()));
        return R.ok(map);
    }
}

