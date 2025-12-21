package com.example.courseservice.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.courseservice.dto.CourseDTO;
import com.example.courseservice.entity.Course;
import com.example.courseservice.mapper.CourseMapper;
import com.example.courseservice.vo.CourseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 课程服务
 */
@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseMapper courseMapper;

    /**
     * 分页查询课程
     */
    public Page<CourseVO> listCourses(int pageNum, int pageSize, String keyword) {
        Page<Course> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.and(w -> w.like(Course::getCourseName, keyword)
                    .or().like(Course::getCourseCode, keyword));
        }
        
        wrapper.orderByDesc(Course::getCreateTime);
        Page<Course> coursePage = courseMapper.selectPage(page, wrapper);
        
        Page<CourseVO> voPage = new Page<>(pageNum, pageSize, coursePage.getTotal());
        List<CourseVO> voList = coursePage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 根据ID查询课程
     */
    public CourseVO getCourseById(Long id) {
        Course course = courseMapper.selectById(id);
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }
        return convertToVO(course);
    }

    /**
     * 创建课程
     */
    @Transactional
    public CourseVO createCourse(CourseDTO dto) {
        // 检查课程编号是否已存在
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Course::getCourseCode, dto.getCourseCode());
        if (courseMapper.selectCount(wrapper) > 0) {
            throw new RuntimeException("课程编号已存在");
        }
        
        Course course = new Course();
        BeanUtils.copyProperties(dto, course);
        course.setCreateTime(LocalDateTime.now());
        course.setUpdateTime(LocalDateTime.now());
        
        courseMapper.insert(course);
        return convertToVO(course);
    }

    /**
     * 更新课程
     */
    @Transactional
    public CourseVO updateCourse(Long id, CourseDTO dto) {
        Course course = courseMapper.selectById(id);
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }
        
        // 检查课程编号是否与其他课程重复
        if (!course.getCourseCode().equals(dto.getCourseCode())) {
            LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Course::getCourseCode, dto.getCourseCode());
            wrapper.ne(Course::getId, id);
            if (courseMapper.selectCount(wrapper) > 0) {
                throw new RuntimeException("课程编号已存在");
            }
        }
        
        BeanUtils.copyProperties(dto, course);
        course.setUpdateTime(LocalDateTime.now());
        
        courseMapper.updateById(course);
        return convertToVO(course);
    }

    /**
     * 删除课程
     */
    @Transactional
    public void deleteCourse(Long id) {
        Course course = courseMapper.selectById(id);
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }
        courseMapper.deleteById(id);
    }

    /**
     * 实体转VO
     */
    private CourseVO convertToVO(Course course) {
        CourseVO vo = new CourseVO();
        BeanUtils.copyProperties(course, vo);
        return vo;
    }
}
