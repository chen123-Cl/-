package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.Proposal;
import com.jlwl.mapper.ProposalMapper;
import com.jlwl.service.ProposalService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ProposalServiceImpl extends ServiceImpl<ProposalMapper, Proposal> implements ProposalService {

    @Override
    public List<Proposal> findByStudentId(Long studentId) {
        return baseMapper.selectByStudentId(studentId);
    }

    @Override
    public List<Proposal> findByTeacherAndStatus(Long teacherId, Integer status) {
        return baseMapper.selectByTeacherAndStatus(teacherId, status);
    }

    @Override
    public void submitProposal(Proposal proposal) {
        proposal.setStatus(0);
        save(proposal);
    }

    @Override
    public void reviewProposal(Long id, Integer status, String comment) {
        Proposal proposal = getById(id);
        proposal.setStatus(status);
        proposal.setTeacherComment(comment);
        proposal.setReviewTime(new Date());
        updateById(proposal);
    }
}
