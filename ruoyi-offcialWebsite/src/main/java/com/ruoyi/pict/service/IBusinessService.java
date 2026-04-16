package com.ruoyi.pict.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.Business;
import com.ruoyi.pict.domain.BusinessOss;
import com.ruoyi.system.domain.vo.SysOssVo;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collection;
import java.util.List;

public interface IBusinessService {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-06-30 15:34
 */
    //查询业务内容的数据并分页
    TableDataInfo<Business> queryBusiness(Business bu, PageQuery pageQuery);
    //查询业务内容的数据
    List<Business> selectBusiness();
    //批量删除业务内容数据
    Boolean deIdBusiness(Collection<Long> ids, Boolean isValid);
    //查询图标存放数据
    List<BusinessOss> queryBusinessOss();
    //新增数据
    int addBusiness(Business business);
    //修改数据
    int updateBusiness(Business business);
    //查询需要修改的数据
    Business selectBusinessId(long id);
    BusinessOss upBusiness(MultipartFile file);
}
