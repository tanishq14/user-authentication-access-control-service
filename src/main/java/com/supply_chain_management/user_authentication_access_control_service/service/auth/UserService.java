package com.supply_chain_management.user_authentication_access_control_service.service.auth;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetailsService;
import com.supply_chain_management.user_authentication_access_control_service.entity.User;

public interface UserService {
    UserDetailsService userDetailsService();
    Optional<User> getSupplier();
}
