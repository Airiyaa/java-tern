package com.example.gradeservice.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.gradeservice.dto.GradeDTO;
import com.example.gradeservice.entity.Grade;
import com.example.gradeservice.mapper.GradeMapper;
import com.example.gradeservice.vo.GradeVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 成绩服务
 */
@Service
@RequiredArgsConstructor
public class GradeService {

    private final GradeMapper gradeMapper;

    /**
     * 录入或更新成绩
     */
    @Transactional
    public GradeVO saveGrade(GradeDTO dto) {
        // 检查是否已存在成绩记录
        LambdaQueryWrapper<Grade> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Grade::getStudentId, dto.getStudentId())
                .eq(Grade::getTeachingClassId, dto.getTeachingClassId());
        
        Grade grade = gradeMapper.selectOne(wrapper);
        
        if (grade == null) {
            // 新建成绩记录
            grade = new Grade();
            grade.setCreateTime(LocalDateTime.now());
        }
        
        BeanUtils.copyProperties(dto, grade);
        
        // 计算总评成绩（平时30% + 期中20% + 期末50%）
        grade.setTotalScore(calculateTotalScore(
                grade.getRegularScore(),
                grade.getMidtermScore(),
                grade.getFinalScore()
        ));
        
        // 计算等级
        grade.setGradeLevel(calculateGradeLevel(grade.getTotalScore()));
        
        grade.setUpdateTime(LocalDateTime.now());
        
        if (grade.getId() == null) {
            gradeMapper.insert(grade);
        } else {
            gradeMapper.updateById(grade);
        }
        
        return convertToVO(grade);
    }

    /**
     * 查询学生成绩列表
     */
    public Page<GradeVO> listStudentGrades(Long studentId, int pageNum, int pageSize) {
        Page<Grade> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Grade> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Grade::getStudentId, studentId)
                .orderByDesc(Grade::getUpdateTime);
        
        Page<Grade> gradePage = gradeMapper.selectPage(page, wrapper);
        
        Page<GradeVO> voPage = new Page<>(pageNum, pageSize, gradePage.getTotal());
        List<GradeVO> voList = gradePage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 查询教学班级的所有成绩
     */
    public Page<GradeVO> listClassGrades(Long teachingClassId, int pageNum, int pageSize) {
        Page<Grade> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Grade> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Grade::getTeachingClassId, teachingClassId)
                .orderByDesc(Grade::getTotalScore);
        
        Page<Grade> gradePage = gradeMapper.selectPage(page, wrapper);
        
        Page<GradeVO> voPage = new Page<>(pageNum, pageSize, gradePage.getTotal());
        List<GradeVO> voList = gradePage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 根据ID查询成绩
     */
    public GradeVO getGradeById(Long id) {
        Grade grade = gradeMapper.selectById(id);
        if (grade == null) {
            throw new RuntimeException("成绩记录不存在");
        }
        return convertToVO(grade);
    }

    /**
     * 删除成绩
     */
    @Transactional
    public void deleteGrade(Long id) {
        Grade grade = gradeMapper.selectById(id);
        if (grade == null) {
            throw new RuntimeException("成绩记录不存在");
        }
        gradeMapper.deleteById(id);
    }

    /**
     * 计算总评成绩
     */
    private BigDecimal calculateTotalScore(BigDecimal regular, BigDecimal midterm, BigDecimal finalScore) {
        if (regular == null || midterm == null || finalScore == null) {
            return null;
        }
        
        BigDecimal total = regular.multiply(new BigDecimal("0.3"))
                .add(midterm.multiply(new BigDecimal("0.2")))
                .add(finalScore.multiply(new BigDecimal("0.5")));
        
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * 计算等级
     */
    private String calculateGradeLevel(BigDecimal totalScore) {
        if (totalScore == null) {
            return null;
        }
        
        if (totalScore.compareTo(new BigDecimal("90")) >= 0) {
            return "A";
        } else if (totalScore.compareTo(new BigDecimal("80")) >= 0) {
            return "B";
        } else if (totalScore.compareTo(new BigDecimal("70")) >= 0) {
            return "C";
        } else if (totalScore.compareTo(new BigDecimal("60")) >= 0) {
            return "D";
        } else {
            return "F";
        }
    }

    /**
     * 实体转VO
     */
    private GradeVO convertToVO(Grade grade) {
        GradeVO vo = new GradeVO();
        BeanUtils.copyProperties(grade, vo);
        
        // 可以在这里调用course-service获取课程名称
        // 为简化，这里暂时不做跨服务查询
        
        return vo;
    }
}
