package com.vehicleparkingsystem.auth_service.dto;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class UserResponse {

    private UUID id;

    private String name;

    private String email;

    private String phone;

    private String role;

}