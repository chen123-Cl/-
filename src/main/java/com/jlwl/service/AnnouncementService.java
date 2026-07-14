package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.Announcement;

import java.util.List;

public interface AnnouncementService extends IService<Announcement> {
    List<Announcement> findByRole(Integer role);
}
