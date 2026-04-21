package com.example.lab_spring_boot_redis.mapper;

import com.example.lab_spring_boot_redis.dto.UserDtoRequest;
import com.example.lab_spring_boot_redis.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {
    User toEntity(UserDtoRequest userDtoRequest);
}
