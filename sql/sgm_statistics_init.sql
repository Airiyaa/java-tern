CREATE DATABASE IF NOT EXISTS sgm_statistics CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE sgm_statistics;

-- 统计数据表（只读服务，用于展示统计结果）
CREATE TABLE IF NOT EXISTS course_statistics (
  id BIGINT NOT NULL AUTO_INCREMENT,
  course_id BIGINT NOT NULL,
  course_name VARCHAR(255) NOT NULL,
  enrollment_count BIGINT NOT NULL,
  average_grade DECIMAL(5,2),
  pass_rate DECIMAL(5,2),
  stat_date DATE NOT NULL,
  create_time DATETIME NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_course_date (course_id, stat_date)
);