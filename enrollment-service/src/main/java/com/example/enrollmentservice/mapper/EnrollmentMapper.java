package com.example.enrollmentservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.enrollmentservice.entity.Enrollment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 选课记录Mapper
 */
@Mapper
public interface EnrollmentMapper extends BaseMapper<Enrollment> {
}
