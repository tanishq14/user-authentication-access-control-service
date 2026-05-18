package com.supply_chain_management.user_authentication_access_control_service.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
