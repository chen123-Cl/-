package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.Thesis;
import com.jlwl.mapper.ThesisMapper;
import com.jlwl.service.ThesisService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ThesisServiceImpl extends ServiceImpl<ThesisMapper, Thesis> implements ThesisService {

    @Override
    public List<Thesis> findByStudentId(Long studentId) {
        return baseMapper.selectByStudentId(studentId);
    }

    @Override
    public List<Thesis> findByTeacherAndStatus(Long teacherId, Integer status) {
        return baseMapper.selectByTeacherAndStatus(teacherId, status);
    }

    @Override
    public void uploadThesis(Thesis thesis) {
        // 查找该学生已有的论文记录
        List<Thesis> existing = findByStudentId(thesis.getStudentId());
        if (!existing.isEmpty()) {
            Thesis latest = existing.get(0);
            latest.setFileUrl(thesis.getFileUrl());
            latest.setTitle(thesis.getTitle());
            latest.setVersion(latest.getVersion() + 1);
            latest.setStatus(0);
            updateById(latest);
        } else {
            thesis.setVersion(1);
            thesis.setStatus(0);
            save(thesis);
        }
    }

    @Override
    public void reviewThesis(Long id, Integer status, String comment) {
        Thesis thesis = getById(id);
        thesis.setStatus(status);
        thesis.setTeacherComment(comment);
        thesis.setReviewTime(new Date());
        updateById(thesis);
    }
}
