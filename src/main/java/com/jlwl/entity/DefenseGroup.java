package com.jlwl.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.util.Date;

@TableName("defense_group")
public class DefenseGroup {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long batchId;
    private String groupName;
    private String location;
    private Date defenseTime;
    private Date createTime;

    @TableField(exist = false)
    private String batchName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBatchId() { return batchId; }
    public void setBatchId(Long batchId) { this.batchId = batchId; }
    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Date getDefenseTime() { return defenseTime; }
    public void setDefenseTime(Date defenseTime) { this.defenseTime = defenseTime; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public String getBatchName() { return batchName; }
    public void setBatchName(String batchName) { this.batchName = batchName; }
}
