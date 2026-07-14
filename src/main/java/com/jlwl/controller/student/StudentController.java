package com.jlwl.controller.student;

import com.jlwl.common.result.Result;
import com.jlwl.entity.*;
import com.jlwl.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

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
    @Autowired
    private AnnouncementService announcementService;

    // ==================== 选题管理 ====================

    @GetMapping("/topic/list")
    public Result<?> topicList(@RequestParam(required = false) String year) {
        List<Topic> list;
        if (year != null && !year.isEmpty()) {
            list = topicService.findPassedByYear(year);
        } else {
            list = topicService.findPassedByYear(String.valueOf(java.time.Year.now().getValue()));
        }
        return Result.ok(list);
    }

    @GetMapping("/topic/detail/{id}")
    public Result<?> topicDetail(@PathVariable Long id) {
        Topic topic = topicService.getById(id);
        return Result.ok(topic);
    }

    @PostMapping("/topic/select")
    public Result<?> selectTopic(@RequestBody java.util.Map<String, Object> params, HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        Long topicId = Long.valueOf(params.get("topicId").toString());
        Integer orderNum = Integer.valueOf(params.get("orderNum").toString());
        topicSelectionService.selectTopic(studentId, topicId, orderNum);
        return Result.ok("选题成功");
    }

    @GetMapping("/topic/my")
    public Result<?> myTopics(HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        return Result.ok(topicSelectionService.findByStudentId(studentId));
    }

    // ==================== 开题报告 ====================

    @PostMapping("/proposal/submit")
    public Result<?> submitProposal(@RequestBody Proposal proposal, HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        proposal.setStudentId(studentId);
        proposalService.submitProposal(proposal);
        return Result.ok("提交成功");
    }

    @GetMapping("/proposal/my")
    public Result<?> myProposal(HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        return Result.ok(proposalService.findByStudentId(studentId));
    }

    // ==================== 中期检查 ====================

    @PostMapping("/midterm/submit")
    public Result<?> submitMidterm(@RequestBody MidtermCheck midterm, HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        midterm.setStudentId(studentId);
        midtermCheckService.submitMidterm(midterm);
        return Result.ok("提交成功");
    }

    @GetMapping("/midterm/my")
    public Result<?> myMidterm(HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        return Result.ok(midtermCheckService.findByStudentId(studentId));
    }

    // ==================== 论文管理 ====================

    @PostMapping("/thesis/upload")
    public Result<?> uploadThesis(@RequestBody Thesis thesis, HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        thesis.setStudentId(studentId);
        thesisService.uploadThesis(thesis);
        return Result.ok("上传成功");
    }

    @GetMapping("/thesis/my")
    public Result<?> myThesis(HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        return Result.ok(thesisService.findByStudentId(studentId));
    }

    // ==================== 答辩信息 ====================

    @GetMapping("/defense/my")
    public Result<?> myDefense(HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        DefenseMember member = defenseMemberService.findByStudentId(studentId);
        return Result.ok(member);
    }

    @GetMapping("/defense/scores")
    public Result<?> myDefenseScores(HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        return Result.ok(defenseScoreService.findByStudentId(studentId));
    }

    // ==================== 成绩查询 ====================

    @GetMapping("/grade/my")
    public Result<?> myGrade(HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        Grade grade = gradeService.findByStudentId(studentId);
        return Result.ok(grade);
    }

    // ==================== 公告 ====================

    @GetMapping("/announcement/list")
    public Result<?> announcementList(HttpServletRequest request) {
        Integer role = (Integer) request.getAttribute("role");
        return Result.ok(announcementService.findByRole(role));
    }
}
