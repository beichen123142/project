package com.ruoyi.pict.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * @author ruoyi
 * @date 2023-04-10
 */
@Data
@TableName("sys_bidding_information")
public class BiddingInformation  {

    private static final long serialVersionUID=1L;

    @ApiModelProperty("主键id")
    @TableId(type = IdType.AUTO)//主键自增
    private Integer id;

    @ApiModelProperty("项目名称")
    private String proName;

    @ApiModelProperty("项目采购人")
    private String proPurchaser;

    @ApiModelProperty("报名开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date enrollStart;

    @ApiModelProperty("报名结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date enrollEnd;

    @ApiModelProperty("报名状态")
    private String proStatus;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();


}
