package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.Major;
import com.jlwl.mapper.MajorMapper;
import com.jlwl.service.MajorService;
import org.springframework.stereotype.Service;

@Service
public class MajorServiceImpl extends ServiceImpl<MajorMapper, Major> implements MajorService {
}
