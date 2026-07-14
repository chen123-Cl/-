package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.Grade;
import com.jlwl.mapper.GradeMapper;
import com.jlwl.service.GradeService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class GradeServiceImpl extends ServiceImpl<GradeMapper, Grade> implements GradeService {

    @Override
    public Grade findByStudentId(Long studentId) {
        return baseMapper.selectByStudentId(studentId);
    }

    @Override
    public List<Grade> findByClassId(Long classId) {
        return baseMapper.selectByClassId(classId);
    }

    @Override
    public void updateScore(Long studentId, String scoreType, BigDecimal score) {
        Grade grade = findByStudentId(studentId);
        if (grade == null) {
            grade = new Grade();
            grade.setStudentId(studentId);
        }

        switch (scoreType) {
            case "topic":
                grade.setTopicScore(score);
                break;
            case "proposal":
                grade.setProposalScore(score);
                break;
            case "midterm":
                grade.setMidtermScore(score);
                break;
            case "thesis":
                grade.setThesisScore(score);
                break;
            case "defense":
                grade.setDefenseScore(score);
                break;
        }

        // 计算最终成绩 (各环节权重: 选题10%, 开题15%, 中期15%, 论文30%, 答辩30%)
        BigDecimal finalScore = BigDecimal.ZERO;
        int count = 0;
        if (grade.getTopicScore() != null) { finalScore = finalScore.add(grade.getTopicScore().multiply(new BigDecimal("0.10"))); count++; }
        if (grade.getProposalScore() != null) { finalScore = finalScore.add(grade.getProposalScore().multiply(new BigDecimal("0.15"))); count++; }
        if (grade.getMidtermScore() != null) { finalScore = finalScore.add(grade.getMidtermScore().multiply(new BigDecimal("0.15"))); count++; }
        if (grade.getThesisScore() != null) { finalScore = finalScore.add(grade.getThesisScore().multiply(new BigDecimal("0.30"))); count++; }
        if (grade.getDefenseScore() != null) { finalScore = finalScore.add(grade.getDefenseScore().multiply(new BigDecimal("0.30"))); count++; }

        if (count == 5) {
            grade.setFinalScore(finalScore.setScale(2, RoundingMode.HALF_UP));
        }

        if (grade.getId() == null) {
            save(grade);
        } else {
            updateById(grade);
        }
    }
}
