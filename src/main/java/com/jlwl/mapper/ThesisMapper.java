package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.Thesis;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ThesisMapper extends BaseMapper<Thesis> {

    @Select("SELECT t.*, u.name as student_name FROM thesis t " +
            "LEFT JOIN sys_user u ON t.student_id = u.id " +
            "WHERE t.student_id = #{studentId} ORDER BY t.create_time DESC")
    List<Thesis> selectByStudentId(@Param("studentId") Long studentId);

    @Select("SELECT t.*, u.name as student_name FROM thesis t " +
            "LEFT JOIN sys_user u ON t.student_id = u.id " +
            "INNER JOIN topic_selection ts ON t.student_id = ts.student_id " +
            "WHERE ts.topic_id IN (SELECT id FROM topic WHERE teacher_id = #{teacherId}) " +
            "AND t.status = #{status} ORDER BY t.create_time DESC")
    List<Thesis> selectByTeacherAndStatus(@Param("teacherId") Long teacherId, @Param("status") Integer status);
}
