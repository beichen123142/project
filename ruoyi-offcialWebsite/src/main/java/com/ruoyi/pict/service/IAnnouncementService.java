package com.ruoyi.pict.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.Announcement;

import java.util.Collection;

public interface IAnnouncementService {
    /**
     * 根据id查询公告
     */
    Announcement queryById(int id);

    /**
     * 查询公告列表
     */
    TableDataInfo<Announcement> queryPageList(Announcement bo, PageQuery pageQuery);

//    /**
//     * 查询【请填写功能名称】列表
//     */
//    List<Announcement> queryList(Announcement bo);
//
    /**
     * 新增【请填写功能名称】
     */
    Boolean insertByBo(Announcement bo);
//
    /**
     * 修改【请填写功能名称】
     */
    Boolean updateByBo(Announcement bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
