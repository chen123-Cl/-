package com.jlwl.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jlwl.entity.Topic;
import com.jlwl.mapper.TopicMapper;
import com.jlwl.service.TopicService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicServiceImpl extends ServiceImpl<TopicMapper, Topic> implements TopicService {

    @Override
    public List<Topic> findByTeacherId(Long teacherId) {
        return baseMapper.selectByTeacherId(teacherId);
    }

    @Override
    public List<Topic> findPassedByYear(String year) {
        return baseMapper.selectPassedByYear(year);
    }

    @Override
    public List<Topic> findByStatusAndYear(Integer status, String year) {
        return baseMapper.selectByStatusAndYear(status, year);
    }

    @Override
    public void addTopic(Topic topic) {
        topic.setStatus(0);
        topic.setCurrentStudents(0);
        save(topic);
    }

    @Override
    public void reviewTopic(Long id, Integer status) {
        Topic topic = getById(id);
        topic.setStatus(status);
        updateById(topic);
    }
}
