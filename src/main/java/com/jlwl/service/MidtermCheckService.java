package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.MidtermCheck;

import java.util.List;

public interface MidtermCheckService extends IService<MidtermCheck> {
    List<MidtermCheck> findByStudentId(Long studentId);
    List<MidtermCheck> findByTeacherAndStatus(Long teacherId, Integer status);
    void submitMidterm(MidtermCheck midtermCheck);
    void reviewMidterm(Long id, Integer status, String comment);
}
