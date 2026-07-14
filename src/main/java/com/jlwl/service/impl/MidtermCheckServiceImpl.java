package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.MidtermCheck;
import com.jlwl.mapper.MidtermCheckMapper;
import com.jlwl.service.MidtermCheckService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MidtermCheckServiceImpl extends ServiceImpl<MidtermCheckMapper, MidtermCheck> implements MidtermCheckService {

    @Override
    public List<MidtermCheck> findByStudentId(Long studentId) {
        return baseMapper.selectByStudentId(studentId);
    }

    @Override
    public List<MidtermCheck> findByTeacherAndStatus(Long teacherId, Integer status) {
        return baseMapper.selectByTeacherAndStatus(teacherId, status);
    }

    @Override
    public void submitMidterm(MidtermCheck midtermCheck) {
        midtermCheck.setStatus(0);
        save(midtermCheck);
    }

    @Override
    public void reviewMidterm(Long id, Integer status, String comment) {
        MidtermCheck midterm = getById(id);
        midterm.setStatus(status);
        midterm.setTeacherComment(comment);
        midterm.setReviewTime(new Date());
        updateById(midterm);
    }
}
