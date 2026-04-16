package com.ruoyi.pict.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("sys_contact")
public class Contact {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-07-07 10:34
 */
    @ApiModelProperty("主键id")
    @TableId(type = IdType.AUTO)
    private long id;

    @ApiModelProperty("数据的键")
    private String coKey;

    @ApiModelProperty("数据的值")
    private String coValue;

    @ApiModelProperty("创建的时间")
    private String coDate;

    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();

    public Contact(String coKey,String coValue,String coDate){
        this.coKey = coKey;
        this.coValue = coValue;
        this.coDate = coDate;
    }
}
