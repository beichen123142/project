package com.ruoyi.web.controller.biz;
import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.util.ObjectUtil;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.pict.domain.Business;
import com.ruoyi.pict.domain.BusinessOss;
import com.ruoyi.pict.service.IBusinessService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.text.SimpleDateFormat;
import java.util.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/business")
public class BusinessController {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-06-30 15:32
 */
    //查询表中所有数据
    private final IBusinessService iBusinessService;
    @GetMapping("/businesslist")
    public TableDataInfo<Business> queryBusiness(Business bu, PageQuery pageQuery){
        TableDataInfo<Business> businessTableDataInfo = iBusinessService.queryBusiness(bu, pageQuery);
        return businessTableDataInfo;
    }
    //批量删除
    @SaCheckPermission("business:delete")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping ("/{ids}")
    public R<Void> deIdBusiness(@PathVariable Long[] ids){
        Boolean aBoolean = iBusinessService.deIdBusiness(Arrays.asList(ids), true);
        return R.ok();
    }
    //查询图标路径
    @GetMapping("/businessoss")
    public R<List<BusinessOss>> queryBusinessOss(){
        List<BusinessOss> businessOsses = iBusinessService.queryBusinessOss();
        return R.ok(businessOsses);
    }
    //新增数据
    @PostMapping("/addbusiness")
    public R<Void> addBusiness(@RequestParam String icon,
                               @RequestParam String businessName,
                               @RequestParam String businessEnglish,
                               @RequestParam String businessIntroduce
                               ){
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = dateFormat.format(new Date());
        Business business = new Business(icon,businessName,businessEnglish,businessIntroduce,format);
        iBusinessService.addBusiness(business);
        return R.ok();
    }
    //修改数据
    @PostMapping("/updatebusiness")
    public R<Void> updateBusiness(@RequestParam long id,
                                  @RequestParam String icon,
                                  @RequestParam String businessName,
                                  @RequestParam String businessEnglish,
                                  @RequestParam String businessIntroduce,
                                  @RequestParam String fileSuffix){
        Long ids = Long.valueOf(id);
        Business business = new Business(ids,icon,businessName,businessEnglish,businessIntroduce,fileSuffix);
        System.out.println(business.getId());
        iBusinessService.updateBusiness(business);
        return R.ok();
    }
    //查询需要修改的数据
    @GetMapping("/selectbusinessid/{id}")
    public R<Business> selectBusinessId(@PathVariable long id){
        Business business = iBusinessService.selectBusinessId(id);
        return R.ok(business);
    }
    //上传图标到oss
    @PostMapping(value = "/upbusiness", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public R<Map<String, String>> upload(@RequestPart("file") MultipartFile file) {
        if (ObjectUtil.isNull(file)) {
            throw new ServiceException("上传文件不能为空");
        }
        BusinessOss oss = iBusinessService.upBusiness(file);
        Map<String, String> map = new HashMap<>(2);
        map.put("url", oss.getIconUrl());
        map.put("fileName", oss.getIconName());
        map.put("ossId", String.valueOf(oss.getId()));
        return R.ok(map);
    }
}

