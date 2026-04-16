package com.ruoyi.pict.service;


import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.BiddingInformation;
import com.ruoyi.pict.domain.vo.BiddingInformationVo;

import java.util.Collection;
import java.util.List;

/**
 * 【请填写功能名称】Service接口
 *
 * @author ruoyi
 * @date 2023-04-10
 */
public interface IBiddingInformationService {

    /**
     * 查询【请填写功能名称】
     */
    BiddingInformationVo queryById(Integer id);

    /**
     * 查询【请填写功能名称】列表
     */
    TableDataInfo<BiddingInformationVo> queryPageList(BiddingInformation bo, PageQuery pageQuery);

    /**
     * 查询【请填写功能名称】列表
     */
    List<BiddingInformationVo> queryList(BiddingInformation bo);

    /**
     * 新增【请填写功能名称】
     */
    Boolean insertByBo(BiddingInformation bo);

    /**
     * 修改【请填写功能名称】
     */
    Boolean updateByBo(BiddingInformation bo);

    /**
     * 校验并批量删除【请填写功能名称】信息
     */
    Boolean deleteWithValidByIds(Collection<Integer> ids, Boolean isValid);
}
