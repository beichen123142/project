package com.ruoyi.pict.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pict.domain.Announcement;
import com.ruoyi.pict.domain.News;
import com.ruoyi.pict.mapper.AnnouncementMapper;
import com.ruoyi.pict.mapper.NewsMapper;
import com.ruoyi.pict.service.IIndexService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class IndexImpl implements IIndexService {
    private final NewsMapper newsMapper;
    private final AnnouncementMapper announcementMapper;


//    public TableDataInfo<Announcement> selectColumn1(Announcement announcement, PageQuery query, String searchValue, String searchColumn){
//        QueryWrapper<Announcement> qw = new QueryWrapper<>();
//        if (StringUtils.isNotBlank(announcement.getAnnouncementType())) {
//            qw.eq("announcement_type", announcement.getAnnouncementType());
//        }
//        if (StringUtils.isNotBlank(searchValue) && StringUtils.isNotBlank(searchColumn)){
//            qw.like(searchColumn, searchValue);
//        }
//        Page<Announcement> page = announcementMapper.selectPage(query.build(), qw);
//        return TableDataInfo.build(page);
//    }

public TableDataInfo<Announcement> selectColumn1(Announcement announcement, int pageNum, int pageSize){
    QueryWrapper<Announcement> qw = new QueryWrapper<>();
    if (StringUtils.isNotBlank(announcement.getAnnouncementType())) {
        qw.eq("announcement_type", announcement.getAnnouncementType());
    }
    if (StringUtils.isNotBlank(announcement.getAnnouncementTitle())) {
        qw.like("announcement_title", announcement.getAnnouncementTitle());
    }
    PageQuery query = new PageQuery(pageSize, pageNum);
    Page<Announcement> page = announcementMapper.selectPage(query.build(), qw);
    return TableDataInfo.build(page);
}
    public TableDataInfo<News> selectColumn(News news, PageQuery query) {
        QueryWrapper<News> qw = new QueryWrapper<>();
        if (StringUtils.isNotBlank(news.getNewsColumn())) {
            qw.eq("news_column", news.getNewsColumn());
        }
        Page<News> page = newsMapper.selectPage(query.build(), qw);
        return TableDataInfo.build(page);
    }

    public TableDataInfo<News> selectColumn(News news, int pageNum, int pageSize){
        QueryWrapper<News> qw = new QueryWrapper<>();
        if (StringUtils.isNotBlank(news.getNewsColumn())) {
            qw.eq("news_column", news.getNewsColumn());
        }
        PageQuery query = new PageQuery(pageSize, pageNum);
        Page<News> page = newsMapper.selectPage(query.build(), qw);
        return TableDataInfo.build(page);
    }


    @Override
    public TableDataInfo<Announcement> selectColumn1(Announcement announcement, PageQuery pageQuery) {
        return null;
    }


}

