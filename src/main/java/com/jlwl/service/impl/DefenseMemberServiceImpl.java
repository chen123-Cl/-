package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.DefenseMember;
import com.jlwl.mapper.DefenseMemberMapper;
import com.jlwl.service.DefenseMemberService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefenseMemberServiceImpl extends ServiceImpl<DefenseMemberMapper, DefenseMember> implements DefenseMemberService {

    @Override
    public List<DefenseMember> findByGroupId(Long groupId) {
        return baseMapper.selectByGroupId(groupId);
    }

    @Override
    public List<DefenseMember> findByTeacherId(Long teacherId) {
        return baseMapper.selectByTeacherId(teacherId);
    }

    @Override
    public DefenseMember findByStudentId(Long studentId) {
        return baseMapper.selectByStudentId(studentId);
    }
}
