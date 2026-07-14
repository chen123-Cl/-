package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.MidtermCheck;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MidtermCheckMapper extends BaseMapper<MidtermCheck> {

    @Select("SELECT mc.*, u.name as student_name FROM midterm_check mc " +
            "LEFT JOIN sys_user u ON mc.student_id = u.id " +
            "WHERE mc.student_id = #{studentId} ORDER BY mc.create_time DESC")
    List<MidtermCheck> selectByStudentId(@Param("studentId") Long studentId);

    @Select("SELECT mc.*, u.name as student_name FROM midterm_check mc " +
            "LEFT JOIN sys_user u ON mc.student_id = u.id " +
            "INNER JOIN topic_selection ts ON mc.student_id = ts.student_id " +
            "WHERE ts.topic_id IN (SELECT id FROM topic WHERE teacher_id = #{teacherId}) " +
            "AND mc.status = #{status} ORDER BY mc.create_time DESC")
    List<MidtermCheck> selectByTeacherAndStatus(@Param("teacherId") Long teacherId, @Param("status") Integer status);
}
