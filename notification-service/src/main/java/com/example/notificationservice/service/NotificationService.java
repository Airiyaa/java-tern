package com.example.notificationservice.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.notificationservice.dto.NotificationCreateDTO;
import com.example.notificationservice.vo.NotificationVO;

import java.util.List;

public interface NotificationService {
    NotificationVO create(Long userId, NotificationCreateDTO dto);
    List<NotificationVO> listMy(Long userId);
    boolean markRead(Long userId, Long id);
}
