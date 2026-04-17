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
 * 招标信息Service业务层处理
 *
 * @author ruoyi
 * @date 2023-04-10
 */
@RequiredArgsConstructor
@Service
public class BiddingInformationServiceImpl implements IBiddingInformationService {

    private final BiddingInformationMapper baseMapper;

    /**
     * 查询招标信息
     */
    @Override
    public BiddingInformationVo queryById(Integer id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询招标信息列表
     */
    @Override
    public TableDataInfo<BiddingInformationVo> queryPageList(BiddingInformation bo, PageQuery pageQuery) {
        LambdaQueryWrapper<BiddingInformation> lqw = buildQueryWrapper(bo);
        Page<BiddingInformationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询招标信息列表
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
        lqw.like(StringUtils.isNotBlank(bo.getProNumber()), BiddingInformation::getProNumber, bo.getProNumber());
        lqw.like(StringUtils.isNotBlank(bo.getProPurchaser()), BiddingInformation::getProPurchaser, bo.getProPurchaser());
        lqw.like(StringUtils.isNotBlank(bo.getProLocation()), BiddingInformation::getProLocation, bo.getProLocation());
        lqw.like(StringUtils.isNotBlank(bo.getProDirector()), BiddingInformation::getProDirector, bo.getProDirector());
        lqw.like(StringUtils.isNotBlank(bo.getProIndustry()), BiddingInformation::getProIndustry, bo.getProIndustry());
        lqw.like(StringUtils.isNotBlank(bo.getProcurementMethod()), BiddingInformation::getProcurementMethod, bo.getProcurementMethod());
        lqw.eq(bo.getEnrollStart() != null, BiddingInformation::getEnrollStart, bo.getEnrollStart());
        lqw.eq(bo.getEnrollEnd() != null, BiddingInformation::getEnrollEnd, bo.getEnrollEnd());
        lqw.eq(bo.getOpenSealedTenders() != null, BiddingInformation::getOpenSealedTenders, bo.getOpenSealedTenders());
        return lqw;
    }

    /**
     * 新增招标信息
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
     * 修改招标信息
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
        // 项目名称不能为空
        if (StringUtils.isBlank(entity.getProName())) {
            throw new IllegalArgumentException("项目名称不能为空");
        }
        // 项目采购人不能为空
        if (StringUtils.isBlank(entity.getProPurchaser())) {
            throw new IllegalArgumentException("项目采购人不能为空");
        }
        // 报名开始时间不能晚于结束时间
        if (entity.getEnrollStart() != null && entity.getEnrollEnd() != null) {
            if (entity.getEnrollStart().after(entity.getEnrollEnd())) {
                throw new IllegalArgumentException("报名开始时间不能晚于结束时间");
            }
        }
        // 开标时间不能早于报名结束时间
        if (entity.getEnrollEnd() != null && entity.getOpenSealedTenders() != null) {
            if (entity.getOpenSealedTenders().before(entity.getEnrollEnd())) {
                throw new IllegalArgumentException("开标时间不能早于报名结束时间");
            }
        }
    }

    /**
     * 批量删除招标信息
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid) {
        if(isValid){
            // 可以添加业务校验，例如检查是否有关联的报名记录
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
