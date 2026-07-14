package com.jlwl.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jlwl.entity.DefenseGroup;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DefenseGroupMapper extends BaseMapper<DefenseGroup> {

    @Select("SELECT dg.*, db.name as batch_name FROM defense_group dg " +
            "LEFT JOIN defense_batch db ON dg.batch_id = db.id " +
            "WHERE dg.batch_id = #{batchId}")
    List<DefenseGroup> selectByBatchId(@Param("batchId") Long batchId);
}
