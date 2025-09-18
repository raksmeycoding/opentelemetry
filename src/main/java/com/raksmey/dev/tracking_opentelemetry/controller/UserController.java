package com.raksmey.dev.tracking_opentelemetry.controller;

import com.raksmey.dev.tracking_opentelemetry.response.UserRspDto;
import com.raksmey.dev.tracking_opentelemetry.util.mapper.UserMapper;
import dev.raksmey.util.RandomUserUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@Slf4j
@RestController
@RequestMapping("/api")
public class UserController {

    private final RandomUserUtil randomUserUtil;



    public UserController(RandomUserUtil randomUserUtil) {
        this.randomUserUtil = randomUserUtil;
    }

    @PostMapping("/${api.version}/users/genernate")
    public ResponseEntity<UserRspDto> genernateUser() {

        log.info("*** Generating user ***");
        UserRspDto userRspDto = UserMapper.fromEntityToUserRspDto(randomUserUtil.generateRandomUser());
        log.info("Done generated user: {}", userRspDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(userRspDto);
    }


    public CompletableFuture<ResponseEntity<UserRspDto>> genernateUserAsync() {
        return CompletableFuture.supplyAsync(() -> {
            log.info("*** Generating user async ***");
            UserRspDto userRspDto = UserMapper.fromEntityToUserRspDto(randomUserUtil.generateRandomUser());
            log.info("Done generated user async: {}", userRspDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(userRspDto);
        });
    }

}
