package com.jlwl.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.util.Date;

@TableName("defense_batch")
public class DefenseBatch {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private Date startTime;
    private Date endTime;
    private String year;
    private Integer status;
    private Date createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}
