package com.ruoyi.pict.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 【报名  】对象 sys_enroll
 *
 * @author ruoyi
 * @date 2023-04-10
 */

@ApiModel("报名中心")
@TableName("sys_enroll")
@Data
public class Enroll{

    /**
     * id
     */
    @TableId(value = "id")
    private Integer id;
    /**
     * 报名项目名称
     */
    private String enrollProName;
    /**
     * 报名企业
     */
    private String enrollEnterprise;
    /**
     * 联系人
     */
    private String enrollContacts;
    /**
     * 报名时间
     */
    private Date enrollTime;
    /**
     * 报名审核状态
     */
    private String enrollProcessStatus;
    /**
     * 报名人
     */
    private String enrollName;
    /**
     * 请求参数
     */
    @TableField(exist = false)
    private Map<String, Object> params = new HashMap<>();

}
