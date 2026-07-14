package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.Grade;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface GradeMapper extends BaseMapper<Grade> {

    @Select("SELECT g.*, u.name as student_name, u.username FROM grade g " +
            "LEFT JOIN sys_user u ON g.student_id = u.id " +
            "WHERE g.student_id = #{studentId}")
    Grade selectByStudentId(@Param("studentId") Long studentId);

    @Select("SELECT g.*, u.name as student_name, u.username FROM grade g " +
            "LEFT JOIN sys_user u ON g.student_id = u.id " +
            "WHERE u.class_id = #{classId} ORDER BY g.final_score DESC")
    List<Grade> selectByClassId(@Param("classId") Long classId);
}
