package com.jlwl.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.common.exception.BusinessException;
import com.jlwl.entity.Topic;
import com.jlwl.entity.TopicSelection;
import com.jlwl.mapper.TopicSelectionMapper;
import com.jlwl.mapper.TopicMapper;
import com.jlwl.service.TopicSelectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class TopicSelectionServiceImpl extends ServiceImpl<TopicSelectionMapper, TopicSelection> implements TopicSelectionService {

    @Autowired
    private TopicMapper topicMapper;

    @Override
    @Transactional
    public void selectTopic(Long studentId, Long topicId, Integer orderNum) {
        // 检查是否已经选过该课题
        long count = count(new QueryWrapper<TopicSelection>()
                .eq("student_id", studentId)
                .eq("topic_id", topicId));
        if (count > 0) {
            throw new BusinessException("已选择该课题，请勿重复选择");
        }

        // 检查选题数量限制
        long totalSelected = count(new QueryWrapper<TopicSelection>()
                .eq("student_id", studentId));
        if (totalSelected >= 3) {
            throw new BusinessException("最多只能选择3个课题");
        }

        Topic topic = topicMapper.selectById(topicId);
        if (topic == null || topic.getStatus() != 1) {
            throw new BusinessException("课题不存在或未通过审核");
        }
        if (topic.getCurrentStudents() >= topic.getMaxStudents()) {
            throw new BusinessException("该课题已满员");
        }

        TopicSelection selection = new TopicSelection();
        selection.setStudentId(studentId);
        selection.setTopicId(topicId);
        selection.setOrderNum(orderNum);
        selection.setStatus(0);
        save(selection);
    }

    @Override
    public List<TopicSelection> findByTopicId(Long topicId) {
        return baseMapper.selectByTopicId(topicId);
    }

    @Override
    public List<TopicSelection> findByStudentId(Long studentId) {
        return baseMapper.selectByStudentId(studentId);
    }

    @Override
    @Transactional
    public void confirmSelection(Long id, Integer status) {
        TopicSelection selection = getById(id);
        selection.setStatus(status);
        selection.setConfirmTime(new Date());
        updateById(selection);

        if (status == 1) {
            Topic topic = topicMapper.selectById(selection.getTopicId());
            topic.setCurrentStudents(topic.getCurrentStudents() + 1);
            topicMapper.updateById(topic);

            // 拒绝该学生的其他选题
            List<TopicSelection> others = findByStudentId(selection.getStudentId());
            for (TopicSelection other : others) {
                if (!other.getId().equals(id) && other.getStatus() == 0) {
                    other.setStatus(2);
                    updateById(other);
                }
            }
        }
    }
}
