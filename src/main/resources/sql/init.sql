-- =====================================================
-- 毕业设计管理系统 数据库初始化脚本
-- =====================================================

CREATE DATABASE IF NOT EXISTS `biyesheji` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `biyesheji`;

-- -----------------------------------------------------
-- 1. 用户表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `openid` varchar(64) DEFAULT NULL COMMENT '微信openid',
  `username` varchar(50) NOT NULL COMMENT '学号/工号',
  `password` varchar(128) DEFAULT NULL COMMENT '密码',
  `name` varchar(50) NOT NULL COMMENT '姓名',
  `phone` varchar(20) DEFAULT NULL COMMENT '手机号',
  `avatar` varchar(256) DEFAULT NULL COMMENT '头像URL',
  `role` tinyint(4) NOT NULL DEFAULT 2 COMMENT '角色: 0管理员 1教师 2学生',
  `major_id` bigint(20) DEFAULT NULL COMMENT '专业ID',
  `class_id` bigint(20) DEFAULT NULL COMMENT '班级ID',
  `status` tinyint(4) NOT NULL DEFAULT 1 COMMENT '状态: 0禁用 1启用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_role` (`role`),
  KEY `idx_major_class` (`major_id`,`class_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- -----------------------------------------------------
-- 2. 专业表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `major`;
CREATE TABLE `major` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '专业ID',
  `name` varchar(100) NOT NULL COMMENT '专业名称',
  `code` varchar(20) NOT NULL COMMENT '专业代码',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='专业表';

-- -----------------------------------------------------
-- 3. 班级表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `class_info`;
CREATE TABLE `class_info` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '班级ID',
  `name` varchar(50) NOT NULL COMMENT '班级名称',
  `major_id` bigint(20) NOT NULL COMMENT '所属专业ID',
  `grade` int(11) NOT NULL COMMENT '年级',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_major` (`major_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='班级表';

-- -----------------------------------------------------
-- 4. 课题表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `topic`;
CREATE TABLE `topic` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '课题ID',
  `title` varchar(200) NOT NULL COMMENT '课题名称',
  `description` text COMMENT '课题描述',
  `requirements` text COMMENT '要求',
  `teacher_id` bigint(20) NOT NULL COMMENT '出题教师ID',
  `max_students` int(11) NOT NULL DEFAULT 1 COMMENT '最大学生数',
  `current_students` int(11) NOT NULL DEFAULT 0 COMMENT '当前已选人数',
  `status` tinyint(4) NOT NULL DEFAULT 0 COMMENT '状态: 0待审核 1通过 2拒绝',
  `year` varchar(10) NOT NULL COMMENT '届次',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_teacher` (`teacher_id`),
  KEY `idx_year` (`year`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课题表';

-- -----------------------------------------------------
-- 5. 选题记录表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `topic_selection`;
CREATE TABLE `topic_selection` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '记录ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `topic_id` bigint(20) NOT NULL COMMENT '课题ID',
  `order_num` int(11) NOT NULL DEFAULT 1 COMMENT '志愿顺序: 1/2/3',
  `status` tinyint(4) NOT NULL DEFAULT 0 COMMENT '状态: 0待确认 1已确认 2已拒绝',
  `confirm_time` datetime DEFAULT NULL COMMENT '确认时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_student` (`student_id`),
  KEY `idx_topic` (`topic_id`),
  UNIQUE KEY `uk_student_topic` (`student_id`,`topic_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='选题记录表';

-- -----------------------------------------------------
-- 6. 开题报告表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `proposal`;
CREATE TABLE `proposal` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '报告ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `title` varchar(200) NOT NULL COMMENT '题目',
  `content` text COMMENT '内容',
  `file_url` varchar(256) DEFAULT NULL COMMENT '文件地址',
  `status` tinyint(4) NOT NULL DEFAULT 0 COMMENT '状态: 0待审核 1通过 2不通过',
  `teacher_comment` text COMMENT '教师评语',
  `review_time` datetime DEFAULT NULL COMMENT '审核时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_student` (`student_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='开题报告表';

-- -----------------------------------------------------
-- 7. 中期检查表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `midterm_check`;
CREATE TABLE `midterm_check` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '检查ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `progress` text COMMENT '进度说明',
  `problem` text COMMENT '遇到问题',
  `file_url` varchar(256) DEFAULT NULL COMMENT '文件地址',
  `status` tinyint(4) NOT NULL DEFAULT 0 COMMENT '状态: 0待审核 1通过 2不通过',
  `teacher_comment` text COMMENT '教师评语',
  `review_time` datetime DEFAULT NULL COMMENT '审核时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_student` (`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='中期检查表';

-- -----------------------------------------------------
-- 8. 论文表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `thesis`;
CREATE TABLE `thesis` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '论文ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `title` varchar(200) NOT NULL COMMENT '论文题目',
  `file_url` varchar(256) DEFAULT NULL COMMENT '论文文件地址',
  `version` int(11) NOT NULL DEFAULT 1 COMMENT '版本号',
  `status` tinyint(4) NOT NULL DEFAULT 0 COMMENT '状态: 0待审核 1已审核 2退回修改',
  `teacher_comment` text COMMENT '评阅意见',
  `plagiarism_rate` decimal(5,2) DEFAULT NULL COMMENT '查重率',
  `review_time` datetime DEFAULT NULL COMMENT '审核时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_student` (`student_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='论文表';

-- -----------------------------------------------------
-- 9. 答辩批次表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `defense_batch`;
CREATE TABLE `defense_batch` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '批次ID',
  `name` varchar(100) NOT NULL COMMENT '批次名称',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NOT NULL COMMENT '结束时间',
  `year` varchar(10) NOT NULL COMMENT '届次',
  `status` tinyint(4) NOT NULL DEFAULT 0 COMMENT '状态: 0未开始 1进行中 2已结束',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_year` (`year`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='答辩批次表';

-- -----------------------------------------------------
-- 10. 答辩分组表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `defense_group`;
CREATE TABLE `defense_group` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '分组ID',
  `batch_id` bigint(20) NOT NULL COMMENT '批次ID',
  `group_name` varchar(50) NOT NULL COMMENT '组名',
  `location` varchar(100) DEFAULT NULL COMMENT '答辩地点',
  `defense_time` datetime DEFAULT NULL COMMENT '答辩时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_batch` (`batch_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='答辩分组表';

-- -----------------------------------------------------
-- 11. 答辩成员表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `defense_member`;
CREATE TABLE `defense_member` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `group_id` bigint(20) NOT NULL COMMENT '分组ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `teacher_id` bigint(20) DEFAULT NULL COMMENT '评委教师ID',
  `sort_order` int(11) NOT NULL DEFAULT 0 COMMENT '答辩顺序',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_group` (`group_id`),
  KEY `idx_student` (`student_id`),
  UNIQUE KEY `uk_group_student` (`group_id`,`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='答辩成员表';

-- -----------------------------------------------------
-- 12. 答辩评分表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `defense_score`;
CREATE TABLE `defense_score` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `teacher_id` bigint(20) NOT NULL COMMENT '评分教师ID',
  `group_id` bigint(20) NOT NULL COMMENT '分组ID',
  `score` decimal(5,2) DEFAULT NULL COMMENT '评分(0-100)',
  `comment` text COMMENT '评语',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评分时间',
  PRIMARY KEY (`id`),
  KEY `idx_student` (`student_id`),
  KEY `idx_teacher` (`teacher_id`),
  UNIQUE KEY `uk_student_teacher` (`student_id`,`teacher_id`,`group_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='答辩评分表';

-- -----------------------------------------------------
-- 13. 成绩表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `grade`;
CREATE TABLE `grade` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `student_id` bigint(20) NOT NULL COMMENT '学生ID',
  `topic_score` decimal(5,2) DEFAULT NULL COMMENT '选题成绩',
  `proposal_score` decimal(5,2) DEFAULT NULL COMMENT '开题成绩',
  `midterm_score` decimal(5,2) DEFAULT NULL COMMENT '中期成绩',
  `thesis_score` decimal(5,2) DEFAULT NULL COMMENT '论文成绩',
  `defense_score` decimal(5,2) DEFAULT NULL COMMENT '答辩成绩',
  `final_score` decimal(5,2) DEFAULT NULL COMMENT '最终成绩',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student` (`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成绩表';

-- -----------------------------------------------------
-- 14. 公告表
-- -----------------------------------------------------
DROP TABLE IF EXISTS `announcement`;
CREATE TABLE `announcement` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `title` varchar(200) NOT NULL COMMENT '标题',
  `content` text NOT NULL COMMENT '内容',
  `publisher_id` bigint(20) NOT NULL COMMENT '发布者ID',
  `target_role` tinyint(4) DEFAULT NULL COMMENT '目标角色: null全部 0管理员 1教师 2学生',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_target` (`target_role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- -----------------------------------------------------
-- 初始管理员账号
-- -----------------------------------------------------
INSERT INTO `sys_user` (`username`, `password`, `name`, `role`, `status`) VALUES
('admin', 'e10adc3949ba59abbe56e057f20f883e', '系统管理员', 0, 1);

-- -----------------------------------------------------
-- 专业数据
-- -----------------------------------------------------
INSERT INTO `major` (`name`, `code`) VALUES
('计算机科学与技术', 'CS'),
('软件工程', 'SE'),
('信息安全', 'IS');

-- -----------------------------------------------------
-- 班级数据
-- -----------------------------------------------------
INSERT INTO `class_info` (`name`, `major_id`, `grade`) VALUES
('计科2201', 1, 2022),
('计科2202', 1, 2022),
('软工2201', 2, 2022);

-- -----------------------------------------------------
-- 教师账号 (密码: 123456)
-- -----------------------------------------------------
INSERT INTO `sys_user` (`username`, `password`, `name`, `role`, `major_id`, `status`) VALUES
('T001', 'e10adc3949ba59abbe56e057f20f883e', '张老师', 1, 1, 1),
('T002', 'e10adc3949ba59abbe56e057f20f883e', '李老师', 1, 2, 1);

-- -----------------------------------------------------
-- 学生账号 (密码: 123456)
-- -----------------------------------------------------
INSERT INTO `sys_user` (`username`, `password`, `name`, `role`, `major_id`, `class_id`, `status`) VALUES
('S001', 'e10adc3949ba59abbe56e057f20f883e', '王同学', 2, 1, 1, 1),
('S002', 'e10adc3949ba59abbe56e057f20f883e', '赵同学', 2, 1, 1, 1),
('S003', 'e10adc3949ba59abbe56e057f20f883e', '刘同学', 2, 2, 3, 1);
