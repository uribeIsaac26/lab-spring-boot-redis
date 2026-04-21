package com.example.lab_spring_boot_redis.service;

import com.example.lab_spring_boot_redis.dto.UserDtoRequest;
import com.example.lab_spring_boot_redis.entity.User;
import com.example.lab_spring_boot_redis.mapper.UserMapper;
import com.example.lab_spring_boot_redis.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserAsyncService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Async
    public void persisDBAsync(UserDtoRequest dto) {
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        User entity = userMapper.toEntity(dto);
        entity.setId(null);
        userRepository.save(entity);
        System.out.println("DB actualizada en segundo plano.");
    }
}
