package com.ruoyi.pict.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@ApiModel("公告")
@TableName("performance_management")
@Data
public class Performance {

    @ApiModelProperty("主键id")
    @TableId(type = IdType.AUTO)//主键自增
    private long id;

    @ApiModelProperty("项目名称")
    @ExcelProperty(value = "项目名称")
    private String projectName;

    @ApiModelProperty("采购人")
    @ExcelProperty(value = "采购人")
    private String Purchaser;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();


}
