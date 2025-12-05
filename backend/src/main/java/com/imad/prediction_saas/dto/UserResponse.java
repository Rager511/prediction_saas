package com.imad.prediction_saas.dto;

import com.imad.prediction_saas.entity.User.Role;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private Role role;
}
