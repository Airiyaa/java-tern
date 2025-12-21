-- ==========================================
-- 选课服务数据库初始化脚本
-- Database: sgm_enrollment
-- ==========================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS sgm_enrollment DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE sgm_enrollment;

-- ==========================================
-- 1. 选课记录表 (enrollment)
-- ==========================================
DROP TABLE IF EXISTS `enrollment`;
CREATE TABLE `enrollment` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '选课记录ID',
  `student_id` bigint NOT NULL COMMENT '学生ID（关联user-service）',
  `teaching_class_id` bigint NOT NULL COMMENT '教学班级ID（关联course-service）',
  `status` int NOT NULL DEFAULT '0' COMMENT '选课状态（0-已选课 1-已退课）',
  `enroll_time` datetime NOT NULL COMMENT '选课时间',
  `drop_time` datetime DEFAULT NULL COMMENT '退课时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student_class` (`student_id`, `teaching_class_id`),
  KEY `idx_student_id` (`student_id`),
  KEY `idx_teaching_class_id` (`teaching_class_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='选课记录表';

-- ==========================================
-- 插入示例数据（可选）
-- ==========================================
-- 示例：学生ID=2 选了教学班级ID=1,2的课程
-- INSERT INTO `enrollment` (`student_id`, `teaching_class_id`, `status`, `enroll_time`) VALUES
-- (2, 1, 0, NOW()),
-- (2, 2, 0, NOW());
