package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.ClassInfo;
import com.jlwl.mapper.ClassInfoMapper;
import com.jlwl.service.ClassInfoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassInfoServiceImpl extends ServiceImpl<ClassInfoMapper, ClassInfo> implements ClassInfoService {

    @Override
    public List<ClassInfo> findByMajorId(Long majorId) {
        return baseMapper.selectByMajorId(majorId);
    }
}
