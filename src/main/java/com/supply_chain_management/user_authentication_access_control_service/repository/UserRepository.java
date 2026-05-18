package com.supply_chain_management.user_authentication_access_control_service.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.supply_chain_management.user_authentication_access_control_service.entity.User;
import com.supply_chain_management.user_authentication_access_control_service.enums.UserRole;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findFirstByEmail(String email);
    Optional<User> findFirstByRole(UserRole role);
}
