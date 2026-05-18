package com.supply_chain_management.user_authentication_access_control_service.service.auth;

import com.supply_chain_management.user_authentication_access_control_service.dto.RegisterRequest;
import com.supply_chain_management.user_authentication_access_control_service.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse registerUser(RegisterRequest request);
}
