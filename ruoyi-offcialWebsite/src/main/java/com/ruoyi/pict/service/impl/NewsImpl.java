package com.ruoyi.pict.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.pict.domain.News;
import com.ruoyi.pict.mapper.NewsMapper;
import com.ruoyi.pict.service.INewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2023-04-24
 */
@RequiredArgsConstructor
@Service
public class NewsImpl implements INewsService {

    private final NewsMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     */
   @Override
    public News queryById(Integer id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @Override
    public TableDataInfo<News> queryPageList(News bo, PageQuery pageQuery) {
        LambdaQueryWrapper<News> lqw = buildQueryWrapper(bo);
        Page<News> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @Override
    public List<News> queryList(News bo) {
        LambdaQueryWrapper<News> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<News> buildQueryWrapper(News bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<News> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getNewsColumn()), News::getNewsColumn, bo.getNewsColumn());
        lqw.eq(StringUtils.isNotBlank(bo.getReleaseCycle()), News::getReleaseCycle, bo.getReleaseCycle());
        lqw.eq(StringUtils.isNotBlank(bo.getNewsHeadlines()), News::getNewsHeadlines, bo.getNewsHeadlines());
        lqw.eq(bo.getReleaseTime() != null, News::getReleaseTime, bo.getReleaseTime());
        lqw.eq(StringUtils.isNotBlank(bo.getDetailedInformation()), News::getDetailedInformation, bo.getDetailedInformation());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     */
    @Override
    public Boolean insertByBo(News bo) {
        News add = BeanUtil.toBean(bo, News.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改【请填写功能名称】
     */
    @Override
    public Boolean updateByBo(News bo) {
        News update = BeanUtil.toBean(bo, News.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(News entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除【请填写功能名称】
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
