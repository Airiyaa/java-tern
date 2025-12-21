package com.example.notificationservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.notificationservice.dto.NotificationCreateDTO;
import com.example.notificationservice.entity.Notification;
import com.example.notificationservice.mapper.NotificationMapper;
import com.example.notificationservice.service.NotificationService;
import com.example.notificationservice.vo.NotificationVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    private final NotificationMapper notificationMapper;

    @Override
    public NotificationVO create(Long userId, NotificationCreateDTO dto) {
        Notification n = new Notification();
        n.setUserId(userId);
        n.setTitle(dto.getTitle());
        n.setContent(dto.getContent());
        n.setType(dto.getType());
        n.setReadFlag(0);
        n.setCreateTime(LocalDateTime.now());
        notificationMapper.insert(n);
        return toVO(n);
    }

    @Override
    public List<NotificationVO> listMy(Long userId) {
        LambdaQueryWrapper<Notification> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Notification::getUserId, userId)
               .orderByDesc(Notification::getCreateTime);
        return notificationMapper.selectList(wrapper)
                .stream().map(this::toVO).collect(Collectors.toList());
    }

    @Override
    public boolean markRead(Long userId, Long id) {
        Notification n = notificationMapper.selectById(id);
        if (n == null || !n.getUserId().equals(userId)) {
            return false;
        }
        n.setReadFlag(1);
        notificationMapper.updateById(n);
        return true;
    }

    private NotificationVO toVO(Notification n) {
        NotificationVO vo = new NotificationVO();
        BeanUtils.copyProperties(n, vo);
        return vo;
    }
}
