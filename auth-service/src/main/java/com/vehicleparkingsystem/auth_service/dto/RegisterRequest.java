package com.vehicleparkingsystem.auth_service.dto;

import com.vehicleparkingsystem.auth_service.entity.Role;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class RegisterRequest {

    private String name;

    private String email;

    private String password;

    private String phone;

}
