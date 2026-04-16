package com.ruoyi.pict.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pict.domain.Announcement;
import com.ruoyi.pict.mapper.AnnouncementMapper;
import com.ruoyi.pict.service.IAnnouncementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;


/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2023-03-24
 */
@RequiredArgsConstructor
@Service
public class AnnouncementImpl implements IAnnouncementService {

    private final AnnouncementMapper baseMapper;
    /**
     * 根据id查询
     */
    @Override
    public Announcement queryById(int id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @Override
    public TableDataInfo<Announcement> queryPageList(Announcement bo, PageQuery pageQuery) {
        Map<String  , Object> params = bo.getParams();
        LambdaQueryWrapper<Announcement> lqw = new LambdaQueryWrapper<Announcement>()
            .like(StringUtils.isNotBlank(bo.getAnReleaseCycle()), Announcement::getAnReleaseCycle, bo.getAnReleaseCycle())
            .eq(StringUtils.isNotBlank(bo.getAnnouncementType()), Announcement::getAnnouncementType,bo.getAnnouncementType())
            .between(params.get("beginCreateTime") != null && params.get("endCreateTime") != null,
                Announcement::getCreatTime, params.get("beginCreateTime"), params.get("endCreateTime"));
        if (StringUtils.isBlank(pageQuery.getOrderByColumn())) {
            pageQuery.setOrderByColumn("id");
            pageQuery.setIsAsc("desc");
        }
        Page<Announcement> page = baseMapper.selectPage(pageQuery.build(), lqw);
        return TableDataInfo.build(page);


    }

//    /**
//     * 查询【请填写功能名称】列表
//     */
//    @Override
//    public List<SysAnnouncementVo> queryList(SysAnnouncementBo bo) {
//        LambdaQueryWrapper<SysAnnouncement> lqw = buildQueryWrapper(bo);
//        return baseMapper.selectVoList(lqw);
//    }

    private LambdaQueryWrapper<Announcement> buildQueryWrapper(Announcement bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Announcement> lqw = Wrappers.lambdaQuery();
//        lqw.eq(Announcement::getAnnouncementType, bo.getAnnouncementType());
        lqw.eq(bo.getCreatTime() != null, Announcement::getCreatTime, bo.getCreatTime());
        lqw.eq(StringUtils.isNotBlank(bo.getDetailedInformation()), Announcement::getDetailedInformation, bo.getDetailedInformation());
//        lqw.eq(Announcement::getAnReleaseCycle, bo.getAnReleaseCycle());
        return lqw;
    }

    /**
     * 新增【请填写功能名称】
     */
    @Override
    public Boolean insertByBo(Announcement bo) {
        Announcement add = BeanUtil.toBean(bo, Announcement.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }
//
    /**
     * 修改【请填写功能名称】
     */
    @Override
    public Boolean updateByBo(Announcement bo) {
        Announcement update = BeanUtil.toBean(bo, Announcement.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }
//
    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Announcement entity){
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
