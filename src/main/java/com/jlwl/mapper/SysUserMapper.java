package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

    @Select("SELECT u.*, m.name as major_name, c.name as class_name FROM sys_user u " +
            "LEFT JOIN major m ON u.major_id = m.id " +
            "LEFT JOIN class_info c ON u.class_id = c.id " +
            "WHERE u.id = #{id}")
    SysUser selectByIdWithInfo(@Param("id") Long id);

    @Select("SELECT u.*, m.name as major_name, c.name as class_name FROM sys_user u " +
            "LEFT JOIN major m ON u.major_id = m.id " +
            "LEFT JOIN class_info c ON u.class_id = c.id " +
            "WHERE u.role = 1 AND u.status = 1")
    List<SysUser> selectAllTeachers();

    @Select("SELECT u.*, m.name as major_name, c.name as class_name FROM sys_user u " +
            "LEFT JOIN major m ON u.major_id = m.id " +
            "LEFT JOIN class_info c ON u.class_id = c.id " +
            "WHERE u.role = 2 AND u.status = 1 AND u.class_id = #{classId}")
    List<SysUser> selectStudentsByClassId(@Param("classId") Long classId);
}
