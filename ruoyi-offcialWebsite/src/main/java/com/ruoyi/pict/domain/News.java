package com.ruoyi.pict.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@ApiModel("新闻")
@TableName("sys_information")
@Data
public class News {

    @ApiModelProperty("主键id")
    @TableId(type = IdType.AUTO)//主键自增
    private int id;

    @ApiModelProperty("所属栏目")
    private String newsColumn;

    @ApiModelProperty("发布周期")
    @Size(min = 0, max = 50, message = "岗位名称长度不能超过{max}个字符")
    private String releaseCycle;

    @ApiModelProperty("新闻标题")
    private String newsHeadlines;

    @ApiModelProperty("具体发布时间")
    @NotNull(message = "发布时间不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date releaseTime;

    @ApiModelProperty("详细新闻信息")
    @NotNull(message = "详细信息不能为空")
    private String detailedInformation;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();


}
