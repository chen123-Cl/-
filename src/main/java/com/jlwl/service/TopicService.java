package com.jlwl.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jlwl.entity.Topic;

import java.util.List;

public interface TopicService extends IService<Topic> {
    List<Topic> findByTeacherId(Long teacherId);
    List<Topic> findPassedByYear(String year);
    List<Topic> findByStatusAndYear(Integer status, String year);
    void addTopic(Topic topic);
    void reviewTopic(Long id, Integer status);
}
