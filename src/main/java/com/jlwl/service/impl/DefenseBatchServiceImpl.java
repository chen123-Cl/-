package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.DefenseBatch;
import com.jlwl.mapper.DefenseBatchMapper;
import com.jlwl.service.DefenseBatchService;
import org.springframework.stereotype.Service;

@Service
public class DefenseBatchServiceImpl extends ServiceImpl<DefenseBatchMapper, DefenseBatch> implements DefenseBatchService {
}
