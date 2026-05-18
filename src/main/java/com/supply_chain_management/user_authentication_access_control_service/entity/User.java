package com.supply_chain_management.user_authentication_access_control_service.entity;

import lombok.Data;
import java.util.List;
import java.util.Collection;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import com.supply_chain_management.user_authentication_access_control_service.enums.UserRole;
import com.supply_chain_management.user_authentication_access_control_service.dto.LoginResponse;
import com.supply_chain_management.user_authentication_access_control_service.dto.RegisterResponse;

@Data
@Entity
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    public RegisterResponse getRegisterUser() {
        RegisterResponse response = new RegisterResponse();
        response.setId(id);
        response.setEmail(email);
        response.setRole(role);
        return response;
    }

    public LoginResponse getLoginUser() {
        LoginResponse response = new LoginResponse();
        response.setId(id);
        response.setEmail(email);
        response.setRole(role);
        return response;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
