package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.Topic;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TopicMapper extends BaseMapper<Topic> {

    @Select("SELECT t.*, u.name as teacher_name FROM topic t " +
            "LEFT JOIN sys_user u ON t.teacher_id = u.id " +
            "WHERE t.teacher_id = #{teacherId} ORDER BY t.create_time DESC")
    List<Topic> selectByTeacherId(@Param("teacherId") Long teacherId);

    @Select("SELECT t.*, u.name as teacher_name FROM topic t " +
            "LEFT JOIN sys_user u ON t.teacher_id = u.id " +
            "WHERE t.status = 1 AND t.year = #{year} ORDER BY t.create_time DESC")
    List<Topic> selectPassedByYear(@Param("year") String year);

    @Select("SELECT t.*, u.name as teacher_name FROM topic t " +
            "LEFT JOIN sys_user u ON t.teacher_id = u.id " +
            "WHERE t.status = #{status} AND t.year = #{year} ORDER BY t.create_time DESC")
    List<Topic> selectByStatusAndYear(@Param("status") Integer status, @Param("year") String year);
}
