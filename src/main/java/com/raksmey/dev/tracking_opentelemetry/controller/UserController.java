package com.raksmey.dev.tracking_opentelemetry.controller;

import com.raksmey.dev.tracking_opentelemetry.response.UserRspDto;
import com.raksmey.dev.tracking_opentelemetry.util.RandomUserService;
import com.raksmey.dev.tracking_opentelemetry.util.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api")
public class UserController {

    private final RandomUserService randomUserService;

    public UserController(RandomUserService randomUserService) {
        this.randomUserService = randomUserService;
    }

    @PostMapping("/${api.version}/users/genernate")
    public ResponseEntity<UserRspDto> genernateUser() {

        log.info("*** Generating user ***");
        UserRspDto userRspDto = UserMapper.fromEntityToUserRspDto(randomUserService.generateRandomUser());
        log.info("Done generated user: {}", userRspDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(userRspDto);
    }

}
