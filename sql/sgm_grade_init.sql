-- ==========================================
-- 成绩服务数据库初始化脚本
-- Database: sgm_grade
-- ==========================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS sgm_grade DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE sgm_grade;

-- ==========================================
-- 1. 成绩表 (grade)
-- ==========================================
DROP TABLE IF EXISTS `grade`;
CREATE TABLE `grade` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '成绩ID',
  `student_id` bigint NOT NULL COMMENT '学生ID（关联user-service）',
  `teaching_class_id` bigint NOT NULL COMMENT '教学班级ID（关联course-service）',
  `regular_score` decimal(5,2) DEFAULT NULL COMMENT '平时成绩',
  `midterm_score` decimal(5,2) DEFAULT NULL COMMENT '期中成绩',
  `final_score` decimal(5,2) DEFAULT NULL COMMENT '期末成绩',
  `total_score` decimal(5,2) DEFAULT NULL COMMENT '总评成绩',
  `grade_level` varchar(10) DEFAULT NULL COMMENT '等级（A/B/C/D/F）',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student_class` (`student_id`, `teaching_class_id`),
  KEY `idx_student_id` (`student_id`),
  KEY `idx_teaching_class_id` (`teaching_class_id`),
  KEY `idx_grade_level` (`grade_level`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='成绩表';

-- ==========================================
-- 插入示例数据（可选）
-- ==========================================
-- 示例：为学生ID=2 添加成绩
-- INSERT INTO `grade` (`student_id`, `teaching_class_id`, `regular_score`, `midterm_score`, `final_score`, `total_score`, `grade_level`) VALUES
-- (2, 1, 85.00, 88.00, 92.00, 89.10, 'B'),
-- (2, 2, 90.00, 92.00, 95.00, 92.90, 'A');
