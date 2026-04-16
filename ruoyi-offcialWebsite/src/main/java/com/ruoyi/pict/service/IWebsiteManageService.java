package com.ruoyi.pict.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.News;

/**
 * 信息栏管理业务层
 */
public interface IWebsiteManageService {
    //查询所有信息
    TableDataInfo<News> queryNews(News news, PageQuery pageQuery);
    //查询栏目的唯一性
    boolean checkNameUnique(News news);
    //新增信息栏
    int insertNews(News news);
    //根据id查询信息
    News selectNewById(int id);
    /**
     * 修改保存岗位信息
     *
     * @param news   岗位信息
     * @return 结果
     */
    int updateNews(News news);


    /**
     * 批量删除岗位信息
     *
     * @param id 需要删除的信息ID
     * @return 结果
     */
    int deleteNewsByIds(Long[] id);

}
