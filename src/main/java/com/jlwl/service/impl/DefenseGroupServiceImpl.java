package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.DefenseGroup;
import com.jlwl.mapper.DefenseGroupMapper;
import com.jlwl.service.DefenseGroupService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefenseGroupServiceImpl extends ServiceImpl<DefenseGroupMapper, DefenseGroup> implements DefenseGroupService {

    @Override
    public List<DefenseGroup> findByBatchId(Long batchId) {
        return baseMapper.selectByBatchId(batchId);
    }
}
