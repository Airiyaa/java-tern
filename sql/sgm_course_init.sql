-- ==========================================
-- 课程服务数据库初始化脚本
-- Database: sgm_course
-- ==========================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS sgm_course DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE sgm_course;

-- ==========================================
-- 1. 课程表 (course)
-- ==========================================
DROP TABLE IF EXISTS `course`;
CREATE TABLE `course` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '课程ID',
  `course_code` varchar(50) NOT NULL COMMENT '课程编号',
  `course_name` varchar(100) NOT NULL COMMENT '课程名称',
  `credits` decimal(3,1) NOT NULL COMMENT '学分',
  `hours` int NOT NULL COMMENT '课时',
  `course_type` varchar(20) NOT NULL COMMENT '课程类型（必修/选修）',
  `description` text COMMENT '课程描述',
  `status` int NOT NULL DEFAULT '1' COMMENT '状态（0-停用 1-启用）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_course_code` (`course_code`),
  KEY `idx_course_type` (`course_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='课程表';

-- ==========================================
-- 2. 教学班级表 (teaching_class)
-- ==========================================
DROP TABLE IF EXISTS `teaching_class`;
CREATE TABLE `teaching_class` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '教学班级ID',
  `course_id` bigint NOT NULL COMMENT '课程ID',
  `teacher_id` bigint NOT NULL COMMENT '教师ID（关联user-service）',
  `class_name` varchar(100) NOT NULL COMMENT '班级名称',
  `semester` varchar(20) NOT NULL COMMENT '学期（如：2024-2025-1）',
  `class_time` varchar(100) COMMENT '上课时间',
  `classroom` varchar(50) COMMENT '上课地点',
  `capacity` int NOT NULL COMMENT '容量上限',
  `enrolled` int NOT NULL DEFAULT '0' COMMENT '当前已选人数',
  `status` int NOT NULL DEFAULT '1' COMMENT '状态（0-停用 1-开放选课 2-进行中 3-已结束）',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_course_id` (`course_id`),
  KEY `idx_teacher_id` (`teacher_id`),
  KEY `idx_semester` (`semester`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教学班级表';

-- ==========================================
-- 插入示例数据
-- ==========================================

-- 课程示例数据
INSERT INTO `course` (`course_code`, `course_name`, `credits`, `hours`, `course_type`, `description`, `status`) VALUES
('CS101', '计算机科学导论', 3.0, 48, '必修', '介绍计算机科学基础知识', 1),
('CS102', '数据结构与算法', 4.0, 64, '必修', '学习数据结构和算法设计', 1),
('CS201', 'Java程序设计', 3.5, 56, '必修', 'Java编程语言及应用开发', 1),
('CS202', '数据库原理', 3.0, 48, '必修', '关系数据库理论与实践', 1),
('CS301', '软件工程', 3.0, 48, '选修', '软件开发生命周期与项目管理', 1);

-- 教学班级示例数据
INSERT INTO `teaching_class` (`course_id`, `teacher_id`, `class_name`, `semester`, `class_time`, `classroom`, `capacity`, `enrolled`, `status`) VALUES
(1, 1, '计算机科学导论-2024秋-1班', '2024-2025-1', '周一 1-2节', 'A101', 50, 0, 1),
(2, 1, '数据结构与算法-2024秋-1班', '2024-2025-1', '周二 3-4节', 'A102', 45, 0, 1),
(3, 1, 'Java程序设计-2024秋-1班', '2024-2025-1', '周三 5-6节', 'B201', 40, 0, 1),
(4, 1, '数据库原理-2024秋-1班', '2024-2025-1', '周四 7-8节', 'B202', 40, 0, 1),
(5, 1, '软件工程-2024秋-1班', '2024-2025-1', '周五 1-2节', 'C301', 30, 0, 1);
