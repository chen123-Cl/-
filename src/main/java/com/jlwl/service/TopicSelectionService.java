package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.TopicSelection;

import java.util.List;

public interface TopicSelectionService extends IService<TopicSelection> {
    void selectTopic(Long studentId, Long topicId, Integer orderNum);
    List<TopicSelection> findByTopicId(Long topicId);
    List<TopicSelection> findByStudentId(Long studentId);
    void confirmSelection(Long id, Integer status);
}
