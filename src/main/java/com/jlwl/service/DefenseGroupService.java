package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.DefenseGroup;

import java.util.List;

public interface DefenseGroupService extends IService<DefenseGroup> {
    List<DefenseGroup> findByBatchId(Long batchId);
}
