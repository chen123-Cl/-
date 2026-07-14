package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.DefenseScore;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DefenseScoreMapper extends BaseMapper<DefenseScore> {

    @Select("SELECT ds.*, us.name as student_name, ut.name as teacher_name FROM defense_score ds " +
            "LEFT JOIN sys_user us ON ds.student_id = us.id " +
            "LEFT JOIN sys_user ut ON ds.teacher_id = ut.id " +
            "WHERE ds.group_id = #{groupId}")
    List<DefenseScore> selectByGroupId(@Param("groupId") Long groupId);

    @Select("SELECT ds.*, us.name as student_name, ut.name as teacher_name FROM defense_score ds " +
            "LEFT JOIN sys_user us ON ds.student_id = us.id " +
            "LEFT JOIN sys_user ut ON ds.teacher_id = ut.id " +
            "WHERE ds.student_id = #{studentId}")
    List<DefenseScore> selectByStudentId(@Param("studentId") Long studentId);
}
