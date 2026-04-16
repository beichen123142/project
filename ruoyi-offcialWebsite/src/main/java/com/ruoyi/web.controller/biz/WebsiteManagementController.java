package com.ruoyi.web.controller.biz;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.pict.domain.News;
import com.ruoyi.pict.service.IWebsiteManageService;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 网站管理
 */
@RequestMapping("website/manage")
@RequiredArgsConstructor
@RestController
@Slf4j
public class WebsiteManagementController extends BaseController{

    private final IWebsiteManageService iWebsiteManageService;

    @ApiOperation("查询所有新闻")
    @GetMapping("queryNews")
    public TableDataInfo<News> queryPictrue(News news, PageQuery pageQuery){
        return iWebsiteManageService.queryNews(news,pageQuery);
    }

//    @Log(title = "新闻管理", businessType = BusinessType.INSERT)
    @PostMapping("insertNews")
    @SaCheckPermission("system:info:insert")
    public R<Void> add(@Validated @RequestBody News news) {
        return toAjax(iWebsiteManageService.insertNews(news));
    }

    /**
     * 根据id获取详细信息
     *
     * @param id 信息id
     */
    @SaCheckPermission("system:info:query")
    @GetMapping(value = "queryId/{id}")
    public R<News> getInfo(@PathVariable int id) {
        return R.ok(iWebsiteManageService.selectNewById(id));
    }

    @SaCheckPermission("system:info:updata")
    @Log(title = "信息管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public R<Void> edit(@Validated @RequestBody News news) {
        return toAjax(iWebsiteManageService.updateNews(news));
    }

    /**
     * 删除岗位
     *
     * @param id
     */
    @SaCheckPermission("system:info:delete")
    @Log(title = "信息管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{id}")
    public R<Void> remove(@PathVariable Long[] id) {
        return toAjax(iWebsiteManageService.deleteNewsByIds(id));
    }
}

