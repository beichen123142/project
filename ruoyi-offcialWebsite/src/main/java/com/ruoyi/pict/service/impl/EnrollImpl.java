package com.ruoyi.pict.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pict.domain.Enroll;
import com.ruoyi.pict.mapper.EnrollMapper;
import com.ruoyi.pict.service.IEnrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2023-04-10
 */
@RequiredArgsConstructor
@Service
public class EnrollImpl implements IEnrollService {

    private final EnrollMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     */
    @Override
    public Enroll queryById(Integer id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @Override
    public TableDataInfo<Enroll> queryPageList(Enroll bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Enroll> lqw = buildQueryWrapper(bo);
        Page<Enroll> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @Override
    public List<Enroll> queryList(Enroll bo) {
        LambdaQueryWrapper<Enroll> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Enroll> buildQueryWrapper(Enroll bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Enroll> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank((bo.getEnrollName())),Enroll::getEnrollName,bo.getEnrollName());
        lqw.like(StringUtils.isNotBlank(bo.getEnrollProName()), Enroll::getEnrollProName, bo.getEnrollProName());
        lqw.like(StringUtils.isNotBlank(bo.getEnrollEnterprise()), Enroll::getEnrollEnterprise, bo.getEnrollEnterprise());
        lqw.like(StringUtils.isNotBlank(bo.getEnrollContacts()), Enroll::getEnrollContacts, bo.getEnrollContacts());
        lqw.eq(bo.getEnrollTime() != null, Enroll::getEnrollTime, bo.getEnrollTime());
        lqw.eq(StringUtils.isNotBlank(bo.getEnrollProcessStatus()), Enroll::getEnrollProcessStatus, bo.getEnrollProcessStatus());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     */
    @Override
    public Boolean insertByBo(Enroll bo) {
        Enroll add = BeanUtil.toBean(bo, Enroll.class);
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
    public Boolean updateByBo(Enroll bo) {
        Enroll update = BeanUtil.toBean(bo, Enroll.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Enroll entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除【请填写功能名称】
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
