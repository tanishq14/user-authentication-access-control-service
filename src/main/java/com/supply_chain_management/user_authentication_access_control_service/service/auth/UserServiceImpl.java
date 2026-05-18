package com.supply_chain_management.user_authentication_access_control_service.service.auth;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.supply_chain_management.user_authentication_access_control_service.entity.User;
import com.supply_chain_management.user_authentication_access_control_service.enums.UserRole;
import com.supply_chain_management.user_authentication_access_control_service.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
                return userRepository.findFirstByEmail(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));
            }
        };
    }

    public Optional<User> getSupplier() {
        return userRepository.findFirstByRole(UserRole.SUPPLIER);
    }
}
