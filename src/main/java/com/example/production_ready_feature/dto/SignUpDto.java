package com.example.production_ready_feature.dto;

import com.example.production_ready_feature.enums.Role;
import lombok.Data;

import java.util.Set;

@Data
public class SignUpDto {

    private String email;
    private String username;
    private String password;
    private Set<Role> roles;

}
