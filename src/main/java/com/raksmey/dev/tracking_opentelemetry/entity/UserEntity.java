package com.raksmey.dev.tracking_opentelemetry.entity;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@ToString
@Builder
@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String username;

    private String password;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private String address;

    private String city;
}
