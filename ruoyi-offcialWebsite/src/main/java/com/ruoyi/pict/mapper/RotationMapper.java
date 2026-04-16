package com.ruoyi.pict.mapper;

import com.ruoyi.common.core.mapper.BaseMapperPlus;
import com.ruoyi.pict.domain.Performance;
import com.ruoyi.pict.domain.Rotation;
import com.ruoyi.system.domain.SysOss;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

public interface RotationMapper extends BaseMapperPlus<RotationMapper, SysOss, SysOss> {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-06-28 16:09
 */
    List<SysOss> queryName();
}
