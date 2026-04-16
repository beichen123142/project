package com.ruoyi.pict.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.BiddingInformation;
import com.ruoyi.pict.domain.vo.BiddingInformationVo;
import com.ruoyi.pict.mapper.BiddingInformationMapper;
import com.ruoyi.pict.service.IBiddingInformationService;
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
public class BiddingInformationServiceImpl implements IBiddingInformationService {

    private final BiddingInformationMapper baseMapper;

    /**
     * 查询【请填写功能名称】
     */
    @Override
    public BiddingInformationVo queryById(Integer id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @Override
    public TableDataInfo<BiddingInformationVo> queryPageList(BiddingInformation bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BiddingInformation> lqw = buildQueryWrapper(bo);
        Page<BiddingInformationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @Override
    public List<BiddingInformationVo> queryList(BiddingInformation bo) {
        LambdaQueryWrapper<BiddingInformation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<BiddingInformation> buildQueryWrapper(BiddingInformation bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<BiddingInformation> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getProName()), BiddingInformation::getProName, bo.getProName());
        lqw.eq(bo.getEnrollStart() != null, BiddingInformation::getEnrollStart, bo.getEnrollStart());
        lqw.eq(bo.getEnrollEnd() != null, BiddingInformation::getEnrollEnd, bo.getEnrollEnd());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     */
    @Override
    public Boolean insertByBo(BiddingInformation bo) {
        BiddingInformation add = BeanUtil.toBean(bo, BiddingInformation.class);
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
    public Boolean updateByBo(BiddingInformation bo) {
        BiddingInformation update = BeanUtil.toBean(bo, BiddingInformation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(BiddingInformation entity){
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
