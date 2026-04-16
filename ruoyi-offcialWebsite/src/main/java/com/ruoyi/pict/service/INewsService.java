package com.ruoyi.pict.service;

import com.ruoyi.pict.domain.News;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2023-04-24
 */
public interface INewsService {

    /**
     * 查询【请填写功能名称】
     */
    News queryById(Integer id);

    /**
     * 查询【请填写功能名称】列表
     */
    TableDataInfo<News> queryPageList(News bo, PageQuery pageQuery);

    /**
     * 查询【请填写功能名称】列表
     */
    List<News> queryList(News bo);

    /**
     * 新增【请填写功能名称】
     */
    Boolean insertByBo(News bo);

    /**
     * 修改【请填写功能名称】
     */
    Boolean updateByBo(News bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
