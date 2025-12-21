package com.example.courseservice.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.courseservice.dto.TeachingClassDTO;
import com.example.courseservice.entity.Course;
import com.example.courseservice.entity.TeachingClass;
import com.example.courseservice.mapper.CourseMapper;
import com.example.courseservice.mapper.TeachingClassMapper;
import com.example.courseservice.vo.TeachingClassVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 教学班级服务
 */
@Service
@RequiredArgsConstructor
public class TeachingClassService {

    private final TeachingClassMapper teachingClassMapper;
    private final CourseMapper courseMapper;

    /**
     * 分页查询教学班级
     */
    public Page<TeachingClassVO> listTeachingClasses(int pageNum, int pageSize, String semester) {
        Page<TeachingClass> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<TeachingClass> wrapper = new LambdaQueryWrapper<>();
        
        if (semester != null && !semester.isEmpty()) {
            wrapper.eq(TeachingClass::getSemester, semester);
        }
        
        wrapper.orderByDesc(TeachingClass::getCreateTime);
        Page<TeachingClass> classPage = teachingClassMapper.selectPage(page, wrapper);
        
        Page<TeachingClassVO> voPage = new Page<>(pageNum, pageSize, classPage.getTotal());
        List<TeachingClassVO> voList = classPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 根据ID查询教学班级
     */
    public TeachingClassVO getTeachingClassById(Long id) {
        TeachingClass teachingClass = teachingClassMapper.selectById(id);
        if (teachingClass == null) {
            throw new RuntimeException("教学班级不存在");
        }
        return convertToVO(teachingClass);
    }

    /**
     * 创建教学班级
     */
    @Transactional
    public TeachingClassVO createTeachingClass(TeachingClassDTO dto) {
        // 检查课程是否存在
        Course course = courseMapper.selectById(dto.getCourseId());
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }
        
        TeachingClass teachingClass = new TeachingClass();
        BeanUtils.copyProperties(dto, teachingClass);
        teachingClass.setEnrolled(0);
        teachingClass.setCreateTime(LocalDateTime.now());
        teachingClass.setUpdateTime(LocalDateTime.now());
        
        teachingClassMapper.insert(teachingClass);
        return convertToVO(teachingClass);
    }

    /**
     * 更新教学班级
     */
    @Transactional
    public TeachingClassVO updateTeachingClass(Long id, TeachingClassDTO dto) {
        TeachingClass teachingClass = teachingClassMapper.selectById(id);
        if (teachingClass == null) {
            throw new RuntimeException("教学班级不存在");
        }
        
        // 检查课程是否存在
        Course course = courseMapper.selectById(dto.getCourseId());
        if (course == null) {
            throw new RuntimeException("课程不存在");
        }
        
        BeanUtils.copyProperties(dto, teachingClass);
        teachingClass.setUpdateTime(LocalDateTime.now());
        
        teachingClassMapper.updateById(teachingClass);
        return convertToVO(teachingClass);
    }

    /**
     * 删除教学班级
     */
    @Transactional
    public void deleteTeachingClass(Long id) {
        TeachingClass teachingClass = teachingClassMapper.selectById(id);
        if (teachingClass == null) {
            throw new RuntimeException("教学班级不存在");
        }
        teachingClassMapper.deleteById(id);
    }

    /**
     * 增加选课人数
     */
    @Transactional
    public void incrementEnrolled(Long id) {
        TeachingClass teachingClass = teachingClassMapper.selectById(id);
        if (teachingClass == null) {
            throw new RuntimeException("教学班级不存在");
        }
        
        if (teachingClass.getEnrolled() >= teachingClass.getCapacity()) {
            throw new RuntimeException("班级已满员");
        }
        
        teachingClass.setEnrolled(teachingClass.getEnrolled() + 1);
        teachingClass.setUpdateTime(LocalDateTime.now());
        teachingClassMapper.updateById(teachingClass);
    }

    /**
     * 减少选课人数
     */
    @Transactional
    public void decrementEnrolled(Long id) {
        TeachingClass teachingClass = teachingClassMapper.selectById(id);
        if (teachingClass == null) {
            throw new RuntimeException("教学班级不存在");
        }
        
        if (teachingClass.getEnrolled() > 0) {
            teachingClass.setEnrolled(teachingClass.getEnrolled() - 1);
            teachingClass.setUpdateTime(LocalDateTime.now());
            teachingClassMapper.updateById(teachingClass);
        }
    }

    /**
     * 实体转VO
     */
    private TeachingClassVO convertToVO(TeachingClass teachingClass) {
        TeachingClassVO vo = new TeachingClassVO();
        BeanUtils.copyProperties(teachingClass, vo);
        
        // 关联查询课程名称
        Course course = courseMapper.selectById(teachingClass.getCourseId());
        if (course != null) {
            vo.setCourseName(course.getCourseName());
        }
        
        return vo;
    }
}
