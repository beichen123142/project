package com.ruoyi.pict.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.Performance;

import java.util.Collection;
import java.util.List;

public interface IPerformanceService {

    /**
     * 查询【请填写功能名称】
     */
    Performance queryById(Long id);

    /**
     * 查询【请填写功能名称】列表
     */
    TableDataInfo<Performance> queryPageList(Performance bo, PageQuery pageQuery);

    /**
     * 查询【请填写功能名称】列表
     */
    List<Performance> queryList(Performance bo);

    /**
     * 新增【请填写功能名称】
     */
    Boolean insertByBo(Performance bo);

    /**
     * 修改【请填写功能名称】
     */
    Boolean updateByBo(Performance bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
    /**
     * 批量保存
     */
    Boolean saveBatch(List<Performance> list);

}

