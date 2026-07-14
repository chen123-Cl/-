package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.DefenseMember;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DefenseMemberMapper extends BaseMapper<DefenseMember> {

    @Select("SELECT dm.*, us.name as student_name, ut.name as teacher_name FROM defense_member dm " +
            "LEFT JOIN sys_user us ON dm.student_id = us.id " +
            "LEFT JOIN sys_user ut ON dm.teacher_id = ut.id " +
            "WHERE dm.group_id = #{groupId} ORDER BY dm.sort_order")
    List<DefenseMember> selectByGroupId(@Param("groupId") Long groupId);

    @Select("SELECT dm.*, us.name as student_name, ut.name as teacher_name FROM defense_member dm " +
            "LEFT JOIN sys_user us ON dm.student_id = us.id " +
            "LEFT JOIN sys_user ut ON dm.teacher_id = ut.id " +
            "WHERE dm.teacher_id = #{teacherId}")
    List<DefenseMember> selectByTeacherId(@Param("teacherId") Long teacherId);

    @Select("SELECT dm.*, us.name as student_name FROM defense_member dm " +
            "LEFT JOIN sys_user us ON dm.student_id = us.id " +
            "WHERE dm.student_id = #{studentId}")
    DefenseMember selectByStudentId(@Param("studentId") Long studentId);
}
