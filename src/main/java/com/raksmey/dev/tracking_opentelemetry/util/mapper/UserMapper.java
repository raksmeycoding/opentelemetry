package com.raksmey.dev.tracking_opentelemetry.util.mapper;


import com.raksmey.dev.tracking_opentelemetry.response.UserRspDto;
import dev.raksmey.dto.UserRandomDto;

public class UserMapper {

    public static  UserRspDto fromEntityToUserRspDto(UserRandomDto userRandomDto) {
        return UserRspDto.builder()
                .userId(userRandomDto.getUserId())
                .username(userRandomDto.getUsername())
                .phone(userRandomDto.getPhone())
                .email(userRandomDto.getEmail())
                .address(userRandomDto.getAddress())
                .city(userRandomDto.getCity())
                .lastName(userRandomDto.getLastName())
                .firstName(userRandomDto.getFirstName())
                .build();
    }
}
