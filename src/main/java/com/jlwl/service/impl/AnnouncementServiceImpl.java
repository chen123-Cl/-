package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.Announcement;
import com.jlwl.mapper.AnnouncementMapper;
import com.jlwl.service.AnnouncementService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnnouncementServiceImpl extends ServiceImpl<AnnouncementMapper, Announcement> implements AnnouncementService {

    @Override
    public List<Announcement> findByRole(Integer role) {
        return baseMapper.selectByRole(role);
    }
}
