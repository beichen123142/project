package com.ruoyi.pict.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@ApiModel("公告")
    @TableName("sys_announcement")
    @Data
    public class Announcement {

        @ApiModelProperty("主键id")
        @TableId(type = IdType.AUTO)//主键自增
        private int id;

        @ApiModelProperty("公告类型")
        private String announcementType;

        @ApiModelProperty("公告标题")
        private String announcementTitle;

        @ApiModelProperty("创建时间")
        private Date creatTime;

        @ApiModelProperty("公告内容")
        private String detailedInformation;

        @ApiModelProperty("发布周期")
        private String anReleaseCycle;





        /**
         * 请求参数
         */
        @TableField(exist = false)
        private Map<String, Object> params = new HashMap<>();


    }
