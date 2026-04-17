package com.ruoyi.pict.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 招标信息实体类
 *
 * @author ruoyi
 * @date 2023-04-10
 */
@Data
@TableName("sys_bidding_information")
@ApiModel("招标信息")
public class BiddingInformation implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键id")
    @TableId(type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("项目名称")
    private String proName;

    @ApiModelProperty("项目采购人")
    private String proPurchaser;

    @ApiModelProperty("项目编号")
    private String proNumber;

    @ApiModelProperty("所在地区")
    private String proLocation;

    @ApiModelProperty("项目负责人")
    private String proDirector;

    @ApiModelProperty("项目所属行业")
    private String proIndustry;

    @ApiModelProperty("采购方式")
    private String procurementMethod;

    @ApiModelProperty("报名开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date enrollStart;

    @ApiModelProperty("报名结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date enrollEnd;

    @ApiModelProperty("开标时间")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date openSealedTenders;

    @ApiModelProperty("报名费")
    private String registrationFee;

    @ApiModelProperty("报名状态")
    private String proStatus;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();

}
