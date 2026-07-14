package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.Proposal;

import java.util.List;

public interface ProposalService extends IService<Proposal> {
    List<Proposal> findByStudentId(Long studentId);
    List<Proposal> findByTeacherAndStatus(Long teacherId, Integer status);
    void submitProposal(Proposal proposal);
    void reviewProposal(Long id, Integer status, String comment);
}
