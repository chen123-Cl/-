package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.DefenseScore;

import java.math.BigDecimal;
import java.util.List;

public interface DefenseScoreService extends IService<DefenseScore> {
    List<DefenseScore> findByGroupId(Long groupId);
    List<DefenseScore> findByStudentId(Long studentId);
    void submitScore(Long studentId, Long teacherId, Long groupId, BigDecimal score, String comment);
}
