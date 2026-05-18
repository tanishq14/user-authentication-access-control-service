package com.supply_chain_management.user_authentication_access_control_service.dto;

import lombok.Data;
import com.supply_chain_management.user_authentication_access_control_service.enums.UserRole;

@Data
public class RegisterResponse {
    private Long id;
    private String email;
    private UserRole role;
}
