package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.ClassInfo;

import java.util.List;

public interface ClassInfoService extends IService<ClassInfo> {
    List<ClassInfo> findByMajorId(Long majorId);
}
