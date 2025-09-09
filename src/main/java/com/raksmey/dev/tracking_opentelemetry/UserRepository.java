package com.raksmey.dev.tracking_opentelemetry;

import com.raksmey.dev.tracking_opentelemetry.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
