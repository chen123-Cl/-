package com.jlwl.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal;
import java.util.Date;

@TableName("grade")
public class Grade {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long studentId;
    private BigDecimal topicScore;
    private BigDecimal proposalScore;
    private BigDecimal midtermScore;
    private BigDecimal thesisScore;
    private BigDecimal defenseScore;
    private BigDecimal finalScore;
    private Date createTime;
    private Date updateTime;

    @TableField(exist = false)
    private String studentName;
    @TableField(exist = false)
    private String username;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public BigDecimal getTopicScore() { return topicScore; }
    public void setTopicScore(BigDecimal topicScore) { this.topicScore = topicScore; }
    public BigDecimal getProposalScore() { return proposalScore; }
    public void setProposalScore(BigDecimal proposalScore) { this.proposalScore = proposalScore; }
    public BigDecimal getMidtermScore() { return midtermScore; }
    public void setMidtermScore(BigDecimal midtermScore) { this.midtermScore = midtermScore; }
    public BigDecimal getThesisScore() { return thesisScore; }
    public void setThesisScore(BigDecimal thesisScore) { this.thesisScore = thesisScore; }
    public BigDecimal getDefenseScore() { return defenseScore; }
    public void setDefenseScore(BigDecimal defenseScore) { this.defenseScore = defenseScore; }
    public BigDecimal getFinalScore() { return finalScore; }
    public void setFinalScore(BigDecimal finalScore) { this.finalScore = finalScore; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
