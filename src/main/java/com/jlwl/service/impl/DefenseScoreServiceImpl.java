package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.DefenseScore;
import com.jlwl.mapper.DefenseScoreMapper;
import com.jlwl.service.DefenseScoreService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DefenseScoreServiceImpl extends ServiceImpl<DefenseScoreMapper, DefenseScore> implements DefenseScoreService {

    @Override
    public List<DefenseScore> findByGroupId(Long groupId) {
        return baseMapper.selectByGroupId(groupId);
    }

    @Override
    public List<DefenseScore> findByStudentId(Long studentId) {
        return baseMapper.selectByStudentId(studentId);
    }

    @Override
    public void submitScore(Long studentId, Long teacherId, Long groupId, BigDecimal score, String comment) {
        DefenseScore existing = getOne(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<DefenseScore>()
                .eq("student_id", studentId)
                .eq("teacher_id", teacherId)
                .eq("group_id", groupId));

        if (existing != null) {
            existing.setScore(score);
            existing.setComment(comment);
            updateById(existing);
        } else {
            DefenseScore ds = new DefenseScore();
            ds.setStudentId(studentId);
            ds.setTeacherId(teacherId);
            ds.setGroupId(groupId);
            ds.setScore(score);
            ds.setComment(comment);
            save(ds);
        }
    }
}
