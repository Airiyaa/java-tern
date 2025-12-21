package com.example.courseservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.courseservice.entity.Course;
import org.apache.ibatis.annotations.Mapper;

/**
 * 课程Mapper
 */
@Mapper
public interface CourseMapper extends BaseMapper<Course> {
}
