package com.ruoyi.pict.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_business_oss")
public class BusinessOss {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-07-04 15:43
 */
    @ApiModelProperty("主键id")
    @TableId(type = IdType.AUTO)
    private long id;

    @ApiModelProperty("图标名称")
    private String iconName;

    @ApiModelProperty("图标路径")
    private String iconUrl;
}
