package com.jlwl.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jlwl.common.result.PageResult;
import com.jlwl.common.result.Result;
import com.jlwl.entity.*;
import com.jlwl.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private SysUserService userService;
    @Autowired
    private MajorService majorService;
    @Autowired
    private ClassInfoService classInfoService;
    @Autowired
    private TopicService topicService;
    @Autowired
    private TopicSelectionService topicSelectionService;
    @Autowired
    private DefenseBatchService defenseBatchService;
    @Autowired
    private DefenseGroupService defenseGroupService;
    @Autowired
    private DefenseMemberService defenseMemberService;
    @Autowired
    private GradeService gradeService;
    @Autowired
    private AnnouncementService announcementService;

    // ==================== 用户管理 ====================

    @GetMapping("/user/list")
    public Result<?> userList(@RequestParam(defaultValue = "1") int page,
                              @RequestParam(defaultValue = "10") int size,
                              @RequestParam(required = false) String keyword,
                              @RequestParam(required = false) Integer role) {
        QueryWrapper<SysUser> wrapper = new QueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like("name", keyword).or().like("username", keyword));
        }
        if (role != null) {
            wrapper.eq("role", role);
        }
        wrapper.orderByDesc("create_time");
        Page<SysUser> pageResult = userService.page(new Page<>(page, size), wrapper);
        pageResult.getRecords().forEach(u -> u.setPassword(null));
        return Result.ok(new PageResult<>(pageResult.getTotal(), pageResult.getRecords(), page, size));
    }

    @PostMapping("/user/add")
    public Result<?> addUser(@RequestBody SysUser user) {
        SysUser existing = userService.findByUsername(user.getUsername());
        if (existing != null) {
            return Result.error("用户名已存在");
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            user.setPassword("123456");
        }
        userService.save(user);
        return Result.ok("添加成功");
    }

    @PostMapping("/user/import")
    @Transactional
    public Result<?> importUsers(@RequestBody List<SysUser> users) {
        int count = 0;
        for (SysUser user : users) {
            SysUser existing = userService.findByUsername(user.getUsername());
            if (existing == null) {
                if (user.getPassword() == null) {
                    user.setPassword("123456");
                }
                userService.save(user);
                count++;
            }
        }
        return Result.ok("成功导入" + count + "条记录");
    }

    @PutMapping("/user/update")
    public Result<?> updateUser(@RequestBody SysUser user) {
        user.setPassword(null);
        userService.updateById(user);
        return Result.ok("更新成功");
    }

    @DeleteMapping("/user/delete/{id}")
    public Result<?> deleteUser(@PathVariable Long id) {
        userService.removeById(id);
        return Result.ok("删除成功");
    }

    // ==================== 专业管理 ====================

    @GetMapping("/major/list")
    public Result<?> majorList() {
        return Result.ok(majorService.list());
    }

    @PostMapping("/major/add")
    public Result<?> addMajor(@RequestBody Major major) {
        majorService.save(major);
        return Result.ok("添加成功");
    }

    @PutMapping("/major/update")
    public Result<?> updateMajor(@RequestBody Major major) {
        majorService.updateById(major);
        return Result.ok("更新成功");
    }

    @DeleteMapping("/major/delete/{id}")
    public Result<?> deleteMajor(@PathVariable Long id) {
        majorService.removeById(id);
        return Result.ok("删除成功");
    }

    // ==================== 班级管理 ====================

    @GetMapping("/class/list")
    public Result<?> classList(@RequestParam(required = false) Long majorId) {
        QueryWrapper<ClassInfo> wrapper = new QueryWrapper<>();
        if (majorId != null) {
            wrapper.eq("major_id", majorId);
        }
        List<ClassInfo> list = classInfoService.list(wrapper);
        return Result.ok(list);
    }

    @PostMapping("/class/add")
    public Result<?> addClass(@RequestBody ClassInfo classInfo) {
        classInfoService.save(classInfo);
        return Result.ok("添加成功");
    }

    @PutMapping("/class/update")
    public Result<?> updateClass(@RequestBody ClassInfo classInfo) {
        classInfoService.updateById(classInfo);
        return Result.ok("更新成功");
    }

    @DeleteMapping("/class/delete/{id}")
    public Result<?> deleteClass(@PathVariable Long id) {
        classInfoService.removeById(id);
        return Result.ok("删除成功");
    }

    // ==================== 课题管理 ====================

    @GetMapping("/topic/list")
    public Result<?> topicList(@RequestParam(required = false) Integer status,
                               @RequestParam(required = false) String year) {
        List<Topic> list;
        if (status != null && year != null) {
            list = topicService.findByStatusAndYear(status, year);
        } else {
            list = topicService.list();
        }
        return Result.ok(list);
    }

    @PostMapping("/topic/review")
    public Result<?> reviewTopic(@RequestBody Map<String, Object> params) {
        Long id = Long.valueOf(params.get("id").toString());
        Integer status = Integer.valueOf(params.get("status").toString());
        topicService.reviewTopic(id, status);
        return Result.ok("审核成功");
    }

    @GetMapping("/topic/statistics")
    public Result<?> topicStatistics(@RequestParam(required = false) String year) {
        QueryWrapper<TopicSelection> wrapper = new QueryWrapper<>();
        if (year != null) {
            wrapper.inSql("topic_id", "SELECT id FROM topic WHERE year = '" + year + "'");
        }
        long totalSelections = topicSelectionService.count(wrapper);
        long confirmed = topicSelectionService.count(wrapper.eq("status", 1));
        return Result.ok(new java.util.HashMap<String, Object>() {{
            put("totalSelections", totalSelections);
            put("confirmed", confirmed);
        }});
    }

    // ==================== 答辩管理 ====================

    @PostMapping("/defense/batch")
    public Result<?> addDefenseBatch(@RequestBody DefenseBatch batch) {
        defenseBatchService.save(batch);
        return Result.ok("添加成功");
    }

    @GetMapping("/defense/batch/list")
    public Result<?> defenseBatchList() {
        return Result.ok(defenseBatchService.list());
    }

    @PostMapping("/defense/group")
    public Result<?> addDefenseGroup(@RequestBody DefenseGroup group) {
        defenseGroupService.save(group);
        return Result.ok("添加成功");
    }

    @GetMapping("/defense/group/list/{batchId}")
    public Result<?> defenseGroupList(@PathVariable Long batchId) {
        return Result.ok(defenseGroupService.findByBatchId(batchId));
    }

    @PostMapping("/defense/assign")
    @Transactional
    public Result<?> assignStudents(@RequestBody List<DefenseMember> members) {
        for (DefenseMember member : members) {
            DefenseMember existing = defenseMemberService.findByStudentId(member.getStudentId());
            if (existing != null) {
                defenseMemberService.removeById(existing.getId());
            }
            defenseMemberService.save(member);
        }
        return Result.ok("分配成功");
    }

    // ==================== 成绩管理 ====================

    @GetMapping("/grade/statistics")
    public Result<?> gradeStatistics(@RequestParam(required = false) Long classId) {
        List<Grade> grades;
        if (classId != null) {
            grades = gradeService.findByClassId(classId);
        } else {
            grades = gradeService.list();
        }
        return Result.ok(grades);
    }

    @GetMapping("/grade/list")
    public Result<?> gradeList(@RequestParam(required = false) Long classId,
                               @RequestParam(defaultValue = "1") int page,
                               @RequestParam(defaultValue = "10") int size) {
        QueryWrapper<Grade> wrapper = new QueryWrapper<>();
        Page<Grade> pageResult = gradeService.page(new Page<>(page, size), wrapper);
        return Result.ok(new PageResult<>(pageResult.getTotal(), pageResult.getRecords(), page, size));
    }

    // ==================== 公告管理 ====================

    @GetMapping("/announcement/list")
    public Result<?> announcementList() {
        return Result.ok(announcementService.list());
    }

    @PostMapping("/announcement/add")
    public Result<?> addAnnouncement(@RequestBody Announcement announcement) {
        announcementService.save(announcement);
        return Result.ok("发布成功");
    }

    @PutMapping("/announcement/update")
    public Result<?> updateAnnouncement(@RequestBody Announcement announcement) {
        announcementService.updateById(announcement);
        return Result.ok("更新成功");
    }

    @DeleteMapping("/announcement/delete/{id}")
    public Result<?> deleteAnnouncement(@PathVariable Long id) {
        announcementService.removeById(id);
        return Result.ok("删除成功");
    }
}
