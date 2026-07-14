package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.TopicSelection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TopicSelectionMapper extends BaseMapper<TopicSelection> {

    @Select("SELECT ts.*, u.name as student_name, u.username, t.title as topic_title " +
            "FROM topic_selection ts " +
            "LEFT JOIN sys_user u ON ts.student_id = u.id " +
            "LEFT JOIN topic t ON ts.topic_id = t.id " +
            "WHERE ts.topic_id = #{topicId} ORDER BY ts.order_num")
    List<TopicSelection> selectByTopicId(@Param("topicId") Long topicId);

    @Select("SELECT ts.*, u.name as student_name, u.username, t.title as topic_title " +
            "FROM topic_selection ts " +
            "LEFT JOIN sys_user u ON ts.student_id = u.id " +
            "LEFT JOIN topic t ON ts.topic_id = t.id " +
            "WHERE ts.student_id = #{studentId} ORDER BY ts.order_num")
    List<TopicSelection> selectByStudentId(@Param("studentId") Long studentId);

    @Select("SELECT COUNT(*) FROM topic_selection WHERE topic_id = #{topicId} AND status = 1")
    int countConfirmedByTopicId(@Param("topicId") Long topicId);
}
