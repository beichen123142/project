package com.ruoyi.pict.domain.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
/**
 * 用户对象导入VO
 *
 * @author Lion Li
 */
@Data
@NoArgsConstructor
public class PerformanceVo implements Serializable {


    @ExcelProperty(value = "项目名称")
    private String projectName;


    @ExcelProperty(value = "采购人")
    private String Purchaser;

}
