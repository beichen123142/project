package com.ruoyi.pict.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.Enroll;

import java.util.Collection;
import java.util.List;

/**
 * 【报名】Service接口
 *
 * @author ruoyi
 * @date 2023-04-10
 */
public interface IEnrollService {
    /**
     * 查询【请填写功能名称】
     */
    Enroll queryById(Integer id);

    /**
     * 查询【请填写功能名称】列表
     */
    TableDataInfo<Enroll> queryPageList(Enroll bo, PageQuery pageQuery);

    /**
     * 查询【请填写功能名称】列表
     */
    List<Enroll> queryList(Enroll bo);

    /**
     * 新增【请填写功能名称】
     */
    Boolean insertByBo(Enroll bo);

    /**
     * 修改【请填写功能名称】
     */
    Boolean updateByBo(Enroll bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     */
    Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid);
}

