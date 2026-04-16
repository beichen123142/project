package com.ruoyi.pict.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pict.domain.Performance;
import com.ruoyi.pict.mapper.PerformanceMapper;
import com.ruoyi.pict.service.IPerformanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class PerformanceImpl implements IPerformanceService {
    private final PerformanceMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     */
    @Override
    public Performance queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @Override
    public TableDataInfo<Performance> queryPageList(Performance bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Performance> lqw = buildQueryWrapper(bo);
        Page<Performance> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @Override
    public List<Performance> queryList(Performance bo) {
        LambdaQueryWrapper<Performance> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Performance> buildQueryWrapper(Performance bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Performance> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getProjectName()), Performance::getProjectName, bo.getProjectName());
        lqw.eq(StringUtils.isNotBlank(bo.getPurchaser()), Performance::getPurchaser, bo.getPurchaser());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     */
    @Override
    public Boolean insertByBo(Performance bo) {
        Performance add = BeanUtil.toBean(bo, Performance.class);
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
    public Boolean updateByBo(Performance bo) {
        Performance update = BeanUtil.toBean(bo, Performance.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Performance entity){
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
    @Override
    public Boolean saveBatch(List<Performance> list) {
        return baseMapper.insertBatch(list);
    }

}
