package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.Proposal;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProposalMapper extends BaseMapper<Proposal> {

    @Select("SELECT p.*, u.name as student_name FROM proposal p " +
            "LEFT JOIN sys_user u ON p.student_id = u.id " +
            "WHERE p.student_id = #{studentId} ORDER BY p.create_time DESC")
    List<Proposal> selectByStudentId(@Param("studentId") Long studentId);

    @Select("SELECT p.*, u.name as student_name FROM proposal p " +
            "LEFT JOIN sys_user u ON p.student_id = u.id " +
            "INNER JOIN topic_selection ts ON p.student_id = ts.student_id " +
            "WHERE ts.topic_id IN (SELECT id FROM topic WHERE teacher_id = #{teacherId}) " +
            "AND p.status = #{status} ORDER BY p.create_time DESC")
    List<Proposal> selectByTeacherAndStatus(@Param("teacherId") Long teacherId, @Param("status") Integer status);
}
