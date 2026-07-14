package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.ClassInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ClassInfoMapper extends BaseMapper<ClassInfo> {

    @Select("SELECT c.*, m.name as major_name FROM class_info c " +
            "LEFT JOIN major m ON c.major_id = m.id " +
            "WHERE c.major_id = #{majorId}")
    List<ClassInfo> selectByMajorId(@Param("majorId") Long majorId);
}
