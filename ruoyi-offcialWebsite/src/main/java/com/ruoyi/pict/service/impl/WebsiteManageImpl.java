package com.ruoyi.pict.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pict.domain.News;
import com.ruoyi.pict.mapper.NewsMapper;
import com.ruoyi.pict.service.IWebsiteManageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Map;

/**
 * 信息栏接口实现层
 * @wyh
 */
@RequiredArgsConstructor
@Service
public class WebsiteManageImpl implements IWebsiteManageService {

    private final NewsMapper newsMapper;

    @Override
    public TableDataInfo<News> queryNews(News news, PageQuery pageQuery) {
        Map<String, Object> params = news.getParams();
        LambdaQueryWrapper<News> lqw = new LambdaQueryWrapper<News>()
            .like(StringUtils.isNotBlank(news.getReleaseCycle()), News::getReleaseCycle, news.getReleaseCycle())
            .between(params.get("beginTime") != null && params.get("endTime") != null,
                News::getReleaseTime, params.get("beginTime"), params.get("endTime"));
        if (StringUtils.isBlank(pageQuery.getOrderByColumn())) {
            pageQuery.setOrderByColumn("id");
            pageQuery.setIsAsc("desc");
        }
        Page<News> page = newsMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);


    }
    //校验新闻标题是否重复
    @Override
    public boolean checkNameUnique(News news) {
        boolean exists = newsMapper.exists(new LambdaQueryWrapper<News>()
            .eq(News::getNewsHeadlines, news.getNewsHeadlines())
            .ne(ObjectUtil.isNotNull(news.getId()), News::getId, news.getId()));
        return !exists;

    }

    /**
     * 新增保存信息栏
     * @return 结果
     */
    @Override
    public int insertNews(News news) {
        return newsMapper.insert(news);
    }
    @Override
    public News selectNewById(int id) {
        return newsMapper.selectById(id);
    }
    /**
     * 修改保存岗位信息
     *
     * @param news 岗位信息
     * @return 结果
     */
    @Override
    public int updateNews(News news) {
        return newsMapper.updateById(news);
    }

    /**
     * 批量删除岗位信息
     *
     * @param id 需要删除的信息ID
     * @return 结果
     */
    @Override
    public int deleteNewsByIds(Long[] id) {
        return newsMapper.deleteBatchIds(Arrays.asList(id));
    }
}
