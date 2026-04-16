package com.ruoyi.pict.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@ApiModel("轮播图")
@TableName("sys_oss")
@Data
public class Rotation {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-06-28 15:49
 */
//    @ApiModelProperty("主键id")
//    @TableId(type = IdType.AUTO) //自增
//    private long oss_id;
    @ApiModelProperty("文件名称")
    private String file_name;

    public Rotation(String s){
        this.file_name = s;
    }
}
