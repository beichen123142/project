package com.ruoyi.pict.domain.vo;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author ruoyi
 * @date 2023-04-10
 */
@Data
@ExcelIgnoreUnannotated
public class BiddingInformationVo {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @ExcelProperty(value = "主键id")
    private Integer id;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称")
    private String proName;

    /**
     * 项目编号
     */
    @ExcelProperty(value = "项目编号")
    private String proNumber;

    /**
     * 项目采购人
     */
    @ExcelProperty(value = "项目采购人")
    private String proPurchaser;

    /**
     * 所在地区
     */
    @ExcelProperty(value = "所在地区")
    private String proLocation;

    /**
     * 项目负责人
     */
    @ExcelProperty(value = "项目负责人")
    private String proDirector;

    /**
     * 项目所属行业
     */
    @ExcelProperty(value = "项目所属行业")
    private String proIndustry;

    /**
     * 采购方式
     */
    @ExcelProperty(value = "采购方式")
    private String procurementMethod;

    /**
     * 报名开始时间
     */
    @ExcelProperty(value = "报名开始时间")
    private Date enrollStart;

    /**
     * 报名结束时间
     */
    @ExcelProperty(value = "报名结束时间")
    private Date enrollEnd;

    /**
     * 开标时间
     */
    @ExcelProperty(value = "开标时间")
    private Date openSealedTenders;

    /**
     * 报名费
     */
    @ExcelProperty(value = "报名费")
    private String
        registrationFee;


}
