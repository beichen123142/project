package com.ruoyi.pict.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.Announcement;
import com.ruoyi.pict.domain.News;

public interface IIndexService{
    /**
     * 官网查询
     * themleaf
     */
    //关于我们
    TableDataInfo<News> selectColumn(News news, PageQuery pageQuery);
    TableDataInfo<Announcement> selectColumn1(Announcement announcement, PageQuery pageQuery);
}
