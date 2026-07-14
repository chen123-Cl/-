package com.jlwl.controller.teacher;

import com.jlwl.common.result.Result;
import com.jlwl.entity.*;
import com.jlwl.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    @Autowired
    private TopicService topicService;
    @Autowired
    private TopicSelectionService topicSelectionService;
    @Autowired
    private ProposalService proposalService;
    @Autowired
    private MidtermCheckService midtermCheckService;
    @Autowired
    private ThesisService thesisService;
    @Autowired
    private DefenseMemberService defenseMemberService;
    @Autowired
    private DefenseScoreService defenseScoreService;
    @Autowired
    private GradeService gradeService;

    // ==================== 课题管理 ====================

    @GetMapping("/topic/list")
    public Result<?> myTopics(HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        return Result.ok(topicService.findByTeacherId(teacherId));
    }

    @PostMapping("/topic/add")
    public Result<?> addTopic(@RequestBody Topic topic, HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        topic.setTeacherId(teacherId);
        topicService.addTopic(topic);
        return Result.ok("出题成功");
    }

    @GetMapping("/topic/students/{topicId}")
    public Result<?> topicStudents(@PathVariable Long topicId) {
        List<TopicSelection> list = topicSelectionService.findByTopicId(topicId);
        return Result.ok(list);
    }

    @PostMapping("/topic/confirm")
    public Result<?> confirmStudent(@RequestBody Map<String, Object> params) {
        Long id = Long.valueOf(params.get("id").toString());
        Integer status = Integer.valueOf(params.get("status").toString());
        topicSelectionService.confirmSelection(id, status);
        return Result.ok("操作成功");
    }

    // ==================== 开题报告 ====================

    @GetMapping("/proposal/list")
    public Result<?> proposalList(@RequestParam(defaultValue = "0") Integer status, HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        return Result.ok(proposalService.findByTeacherAndStatus(teacherId, status));
    }

    @PostMapping("/proposal/review")
    public Result<?> reviewProposal(@RequestBody Map<String, Object> params) {
        Long id = Long.valueOf(params.get("id").toString());
        Integer status = Integer.valueOf(params.get("status").toString());
        String comment = (String) params.get("comment");
        proposalService.reviewProposal(id, status, comment);

        if (status == 1) {
            Proposal proposal = proposalService.getById(id);
            gradeService.updateScore(proposal.getStudentId(), "proposal", new java.math.BigDecimal("80"));
        }
        return Result.ok("审核成功");
    }

    // ==================== 中期检查 ====================

    @GetMapping("/midterm/list")
    public Result<?> midtermList(@RequestParam(defaultValue = "0") Integer status, HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        return Result.ok(midtermCheckService.findByTeacherAndStatus(teacherId, status));
    }

    @PostMapping("/midterm/review")
    public Result<?> reviewMidterm(@RequestBody Map<String, Object> params) {
        Long id = Long.valueOf(params.get("id").toString());
        Integer status = Integer.valueOf(params.get("status").toString());
        String comment = (String) params.get("comment");
        midtermCheckService.reviewMidterm(id, status, comment);

        if (status == 1) {
            MidtermCheck midterm = midtermCheckService.getById(id);
            gradeService.updateScore(midterm.getStudentId(), "midterm", new java.math.BigDecimal("80"));
        }
        return Result.ok("审核成功");
    }

    // ==================== 论文评阅 ====================

    @GetMapping("/thesis/list")
    public Result<?> thesisList(@RequestParam(defaultValue = "0") Integer status, HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        return Result.ok(thesisService.findByTeacherAndStatus(teacherId, status));
    }

    @PostMapping("/thesis/review")
    public Result<?> reviewThesis(@RequestBody Map<String, Object> params) {
        Long id = Long.valueOf(params.get("id").toString());
        Integer status = Integer.valueOf(params.get("status").toString());
        String comment = (String) params.get("comment");
        thesisService.reviewThesis(id, status, comment);

        if (status == 1) {
            Thesis thesis = thesisService.getById(id);
            gradeService.updateScore(thesis.getStudentId(), "thesis", new java.math.BigDecimal("80"));
        }
        return Result.ok("评阅成功");
    }

    // ==================== 成绩管理 ====================

    @GetMapping("/score/list")
    public Result<?> scoreList(HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        List<DefenseMember> members = defenseMemberService.findByTeacherId(teacherId);
        return Result.ok(members);
    }

    @PostMapping("/score/input")
    public Result<?> inputScore(@RequestBody Map<String, Object> params) {
        Long studentId = Long.valueOf(params.get("studentId").toString());
        java.math.BigDecimal score = new java.math.BigDecimal(params.get("score").toString());
        String comment = (String) params.get("comment");
        Long groupId = Long.valueOf(params.get("groupId").toString());
        Long teacherId = (Long) params.get("teacherId") != null ?
                Long.valueOf(params.get("teacherId").toString()) : null;

        defenseScoreService.submitScore(studentId, teacherId, groupId, score, comment);
        return Result.ok("评分成功");
    }

    // ==================== 答辩信息 ====================

    @GetMapping("/defense/info")
    public Result<?> defenseInfo(HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        List<DefenseMember> members = defenseMemberService.findByTeacherId(teacherId);
        return Result.ok(members);
    }

    @GetMapping("/defense/scores/{groupId}")
    public Result<?> defenseScores(@PathVariable Long groupId) {
        return Result.ok(defenseScoreService.findByGroupId(groupId));
    }

    @PostMapping("/defense/score")
    public Result<?> submitDefenseScore(@RequestBody DefenseScore score, HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        score.setTeacherId(teacherId);
        defenseScoreService.submitScore(score.getStudentId(), teacherId,
                score.getGroupId(), score.getScore(), score.getComment());
        return Result.ok("评分成功");
    }
}
