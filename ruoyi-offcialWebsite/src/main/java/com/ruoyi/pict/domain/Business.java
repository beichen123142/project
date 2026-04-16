package com.ruoyi.pict.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@TableName("sys_business")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Business {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-06-30 15:35
 */
    @ApiModelProperty("主键id")
    @TableId(type = IdType.AUTO)
    private long id;

    @ApiModelProperty("图标")
    private String icon;

    @ApiModelProperty("业务名称")
    private String businessName;

    @ApiModelProperty("英文名称")
    private String businessEnglish;

    @ApiModelProperty("业务内容")
    private String businessIntroduce;

    @ApiModelProperty("文件后缀")
    private String fileSuffix;

    @ApiModelProperty("创建时间")
    private String createDate;
    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();

    public Business(String icon ,String businessName,String businessEnglish,String businessIntroduce,String createDate){
        this.icon = icon;
        this.businessName = businessName;
        this.businessEnglish = businessEnglish;
        this.businessIntroduce = businessIntroduce;
        this.createDate = createDate;
    }
    public Business(long id,String icon ,String businessName,String businessEnglish,String businessIntroduce,String fileSuffix){
        this.id = id;
        this.icon = icon;
        this.businessName = businessName;
        this.businessEnglish = businessEnglish;
        this.businessIntroduce = businessIntroduce;
        this.fileSuffix = fileSuffix;
    }
}
