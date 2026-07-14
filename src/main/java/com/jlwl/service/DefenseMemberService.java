package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.DefenseMember;

import java.util.List;

public interface DefenseMemberService extends IService<DefenseMember> {
    List<DefenseMember> findByGroupId(Long groupId);
    List<DefenseMember> findByTeacherId(Long teacherId);
    DefenseMember findByStudentId(Long studentId);
}
