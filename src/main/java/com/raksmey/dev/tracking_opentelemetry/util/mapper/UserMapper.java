package com.raksmey.dev.tracking_opentelemetry.util.mapper;


import com.raksmey.dev.tracking_opentelemetry.entity.UserEntity;
import com.raksmey.dev.tracking_opentelemetry.response.UserRspDto;

public class UserMapper {

    public static UserRspDto fromEntityToUserRspDto(UserEntity entity) {
        return UserRspDto.builder()
                .userId(entity.getUserId())
                .username(entity.getUsername())
                .phone(entity.getPhone())
                .email(entity.getEmail())
                .address(entity.getAddress())
                .city(entity.getCity())
                .lastName(entity.getLastName())
                .firstName(entity.getFirstName())
                .build();
    }
}
