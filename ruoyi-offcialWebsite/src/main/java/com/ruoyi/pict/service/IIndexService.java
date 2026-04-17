package com.ruoyi.pict.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.Announcement;
import com.ruoyi.pict.domain.News;

/**
 * 官网首页服务接口
 * 用于 Thymeleaf 模板页面的数据查询
 */
public interface IIndexService {

    /**
     * 分页查询新闻列表
     *
     * @param news      查询条件
     * @param pageQuery 分页参数
     * @return 新闻列表
     */
    TableDataInfo<News> selectColumn(News news, PageQuery pageQuery);

    /**
     * 分页查询新闻列表（带页码和页大小参数）
     *
     * @param news      查询条件
     * @param pageNum   页码
     * @param pageSize  页大小
     * @return 新闻列表
     */
    TableDataInfo<News> selectColumn(News news, int pageNum, int pageSize);

    /**
     * 分页查询公告列表
     *
     * @param announcement 查询条件
     * @param pageQuery    分页参数
     * @return 公告列表
     */
    TableDataInfo<Announcement> selectColumn1(Announcement announcement, PageQuery pageQuery);

    /**
     * 分页查询公告列表（带页码和页大小参数）
     *
     * @param announcement 查询条件
     * @param pageNum      页码
     * @param pageSize     页大小
     * @return 公告列表
     */
    TableDataInfo<Announcement> selectColumn1(Announcement announcement, int pageNum, int pageSize);
}
