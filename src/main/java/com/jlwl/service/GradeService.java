package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.Grade;

import java.math.BigDecimal;
import java.util.List;

public interface GradeService extends IService<Grade> {
    Grade findByStudentId(Long studentId);
    List<Grade> findByClassId(Long classId);
    void updateScore(Long studentId, String scoreType, BigDecimal score);
}
