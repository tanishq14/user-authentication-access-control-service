package com.supply_chain_management.user_authentication_access_control_service.service.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityExistsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.supply_chain_management.user_authentication_access_control_service.entity.User;
import com.supply_chain_management.user_authentication_access_control_service.dto.RegisterRequest;
import com.supply_chain_management.user_authentication_access_control_service.dto.RegisterResponse;
import com.supply_chain_management.user_authentication_access_control_service.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    public RegisterResponse registerUser(RegisterRequest request) {
        if(userRepository.findFirstByEmail(request.getEmail()).isPresent()) {
            throw new EntityExistsException("User already present with provided email " + request.getEmail());
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(new BCryptPasswordEncoder().encode(request.getPassword()));
        user.setRole(request.getRole());
        User newUser = userRepository.save(user);
        return newUser.getRegisterUser();
    }
}
