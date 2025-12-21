package com.example.enrollmentservice.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.enrollmentservice.dto.EnrollmentDTO;
import com.example.enrollmentservice.entity.Enrollment;
import com.example.enrollmentservice.mapper.EnrollmentMapper;
import com.example.enrollmentservice.vo.EnrollmentVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 选课服务
 */
@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentMapper enrollmentMapper;
    private final RestTemplate restTemplate;

    @Value("${services.course-service}")
    private String courseServiceUrl;

    /**
     * 学生选课
     */
    @Transactional
    public EnrollmentVO enroll(Long studentId, EnrollmentDTO dto) {
        // 检查是否已选该课
        LambdaQueryWrapper<Enrollment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Enrollment::getStudentId, studentId)
                .eq(Enrollment::getTeachingClassId, dto.getTeachingClassId())
                .eq(Enrollment::getStatus, 0);
        
        if (enrollmentMapper.selectCount(wrapper) > 0) {
            throw new RuntimeException("已选择该课程");
        }
        
        // 调用course-service增加选课人数
        try {
            String url = courseServiceUrl + "/api/v1/teaching-classes/" + dto.getTeachingClassId() + "/increment";
            restTemplate.put(url, null);
        } catch (Exception e) {
            throw new RuntimeException("选课失败：课程服务不可用或班级已满员");
        }
        
        // 创建选课记录
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(studentId);
        enrollment.setTeachingClassId(dto.getTeachingClassId());
        enrollment.setStatus(0);
        enrollment.setEnrollTime(LocalDateTime.now());
        enrollment.setCreateTime(LocalDateTime.now());
        enrollment.setUpdateTime(LocalDateTime.now());
        
        enrollmentMapper.insert(enrollment);
        return convertToVO(enrollment);
    }

    /**
     * 学生退课
     */
    @Transactional
    public void drop(Long studentId, Long enrollmentId) {
        Enrollment enrollment = enrollmentMapper.selectById(enrollmentId);
        if (enrollment == null) {
            throw new RuntimeException("选课记录不存在");
        }
        
        if (!enrollment.getStudentId().equals(studentId)) {
            throw new RuntimeException("无权限操作");
        }
        
        if (enrollment.getStatus() == 1) {
            throw new RuntimeException("已退课，不能重复操作");
        }
        
        // 调用course-service减少选课人数
        try {
            String url = courseServiceUrl + "/api/v1/teaching-classes/" + enrollment.getTeachingClassId() + "/decrement";
            restTemplate.put(url, null);
        } catch (Exception e) {
            throw new RuntimeException("退课失败：课程服务不可用");
        }
        
        // 更新选课记录
        enrollment.setStatus(1);
        enrollment.setDropTime(LocalDateTime.now());
        enrollment.setUpdateTime(LocalDateTime.now());
        
        enrollmentMapper.updateById(enrollment);
    }

    /**
     * 查询学生选课列表
     */
    public Page<EnrollmentVO> listMyEnrollments(Long studentId, int pageNum, int pageSize) {
        Page<Enrollment> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Enrollment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Enrollment::getStudentId, studentId)
                .eq(Enrollment::getStatus, 0)
                .orderByDesc(Enrollment::getEnrollTime);
        
        Page<Enrollment> enrollmentPage = enrollmentMapper.selectPage(page, wrapper);
        
        Page<EnrollmentVO> voPage = new Page<>(pageNum, pageSize, enrollmentPage.getTotal());
        List<EnrollmentVO> voList = enrollmentPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 实体转VO
     */
    private EnrollmentVO convertToVO(Enrollment enrollment) {
        EnrollmentVO vo = new EnrollmentVO();
        BeanUtils.copyProperties(enrollment, vo);
        
        // 可以在这里调用course-service获取课程详细信息
        // 为简化，这里暂时不做跨服务查询
        
        return vo;
    }
}
