package com.ruoyi.pict.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.BeanCopyUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.oss.core.OssClient;
import com.ruoyi.oss.entity.UploadResult;
import com.ruoyi.oss.enumd.AccessPolicyType;
import com.ruoyi.oss.factory.OssFactory;
import com.ruoyi.pict.domain.Business;
import com.ruoyi.pict.domain.BusinessOss;
import com.ruoyi.pict.domain.Performance;
import com.ruoyi.pict.mapper.BusinessMapper;
import com.ruoyi.pict.mapper.BusinessOssMapper;
import com.ruoyi.pict.service.IBusinessService;
import com.ruoyi.system.domain.SysOss;
import com.ruoyi.system.domain.vo.SysOssVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class BusinessServiceImpl implements IBusinessService {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-06-30 15:34
 */
    private final BusinessMapper businessMapper;
    private final BusinessOssMapper businessOssMapper;
    //查询所有数据
    @Override
    public TableDataInfo<Business> queryBusiness(Business bu, PageQuery pageQuery) {
        LambdaQueryWrapper<Business> lqw = buildQueryWrapper(bu);
        Page<Business> businessIPage = businessMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(businessIPage);
    }

    @Override
    public List<Business> selectBusiness() {
        List<Business> businesses = businessMapper.selectList();
        return businesses;
    }

    private LambdaQueryWrapper<Business> buildQueryWrapper(Business bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Business> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getBusinessName()), Business::getBusinessName, bo.getBusinessName());
        lqw.eq(StringUtils.isNotBlank(bo.getCreateDate()), Business::getCreateDate, bo.getCreateDate());
        return lqw;
    }
    //批量删除
    @Override
    public Boolean deIdBusiness(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return businessMapper.deleteBatchIds(ids) > 0;
    }
    //查询图标
    @Override
    public List<BusinessOss> queryBusinessOss() {
        List<BusinessOss> businessOsses = businessOssMapper.selectList();
        return businessOsses;
    }
    //新增数据
    @Override
    public int addBusiness(Business business) {
        int length = business.getIcon().length();
        String substring = business.getIcon().substring(length - 4);
        business.setFileSuffix(substring);
        int insert = businessMapper.insert(business);
        return insert;
    }
    //修改数据
    @Override
    public int updateBusiness(Business business) {
        int i = businessMapper.updateById(business);
        return i;
    }
    //查询数据
    @Override
    public Business selectBusinessId(long id) {
        //mybatis_plus方法需要的参数类型
        LambdaQueryWrapper<Business> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Business::getId, id);
        Business business = businessMapper.selectOne(wrapper);
        return business;
    }

    @Override
    public BusinessOss upBusiness(MultipartFile file) {
        String originalfileName = file.getOriginalFilename();
        String suffix = StringUtils.substring(originalfileName, originalfileName.lastIndexOf("."), originalfileName.length());
        OssClient storage = OssFactory.instance();
        UploadResult uploadResult;
        try {
            uploadResult = storage.uploadSuffix(file.getBytes(), suffix, file.getContentType());
        } catch (IOException e) {
            throw new ServiceException(e.getMessage());
        }
        // 保存文件信息
        String substring = originalfileName.substring(0, originalfileName.length() - 4);
        BusinessOss businessOss = new BusinessOss();
        businessOss.setIconName(substring);
        businessOss.setIconUrl(uploadResult.getUrl());
        businessOssMapper.insert(businessOss);
        // 192.168.50.135:49000/ruoyi/image/2023/07/06/591d6a0685dd480cac23b1b2319087d6
//        http://192.168.50.135:49000/ruoyi/image/2023/07/06/3802b0fc2d6344548cd2cc09dd22706f.jpg
        return this.matchingUrl(businessOss);
    }
    private BusinessOss matchingUrl(BusinessOss oss) {
        OssClient storage = OssFactory.instance("minio");
        // 仅修改桶类型为 private 的URL，临时URL时长为120s
        if (AccessPolicyType.PRIVATE == storage.getAccessPolicy()) {
            oss.setIconUrl(storage.getPrivateUrl(oss.getIconName(), 120));
        }
        return oss;
    }

}
