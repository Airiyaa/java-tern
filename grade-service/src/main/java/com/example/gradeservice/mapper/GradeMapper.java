package com.example.gradeservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.gradeservice.entity.Grade;
import org.apache.ibatis.annotations.Mapper;

/**
 * 成绩Mapper
 */
@Mapper
public interface GradeMapper extends BaseMapper<Grade> {
}
