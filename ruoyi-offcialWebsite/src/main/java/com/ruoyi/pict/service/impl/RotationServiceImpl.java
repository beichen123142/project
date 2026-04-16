package com.ruoyi.pict.service.impl;

import com.ruoyi.pict.domain.Rotation;
import com.ruoyi.pict.mapper.RotationMapper;
import com.ruoyi.pict.service.IRotationService;
import com.ruoyi.system.domain.SysOss;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class RotationServiceImpl implements IRotationService {
    private final RotationMapper rotationMapper;
    @Override
    public List<SysOss> queryName() {
        List<SysOss> rotations = rotationMapper.queryName();
        return rotations;
    }
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-06-28 16:06
 */
}
