package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.Thesis;

import java.util.List;

public interface ThesisService extends IService<Thesis> {
    List<Thesis> findByStudentId(Long studentId);
    List<Thesis> findByTeacherAndStatus(Long teacherId, Integer status);
    void uploadThesis(Thesis thesis);
    void reviewThesis(Long id, Integer status, String comment);
}
