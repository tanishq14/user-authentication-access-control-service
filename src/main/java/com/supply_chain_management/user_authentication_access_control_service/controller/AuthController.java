package com.supply_chain_management.user_authentication_access_control_service.controller;

import java.util.Optional;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.persistence.EntityExistsException;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import com.supply_chain_management.user_authentication_access_control_service.dto.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import com.supply_chain_management.user_authentication_access_control_service.entity.User;
import com.supply_chain_management.user_authentication_access_control_service.repository.UserRepository;
import com.supply_chain_management.user_authentication_access_control_service.service.auth.UserService;
import com.supply_chain_management.user_authentication_access_control_service.service.auth.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request) {
        try {
            RegisterResponse newUser = authService.registerUser(request);
            return new ResponseEntity<>(newUser, HttpStatus.OK);
        } catch (EntityExistsException entityExistsException) {
            return new ResponseEntity<>("User Already Exists", HttpStatus.NOT_ACCEPTABLE);
        } catch (Exception exception) {
            return new ResponseEntity<>("User Registration Not Successful", HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/login")
    public LoginResponse loginUser(@RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        } catch (BadCredentialsException badCredentialsException) {
            throw new BadCredentialsException("Incorrect Username or Password");
        }
        final UserDetails userDetails = userService.userDetailsService().loadUserByUsername(request.getEmail());
        Optional<User> optionalUser = userRepository.findFirstByEmail(userDetails.getUsername());
        LoginResponse response = new LoginResponse();
        if(optionalUser.isPresent()) {
            response.setRole(optionalUser.get().getRole());
            response.setEmail(optionalUser.get().getEmail());
            response.setId(optionalUser.get().getId());
        }
        return response;
    }

    @GetMapping("/supplier")
    public ResponseEntity<?> getSupplier() {
        try {
            Optional<User> supplier = userService.getSupplier();
            if (supplier.isPresent()) {
                SupplierResponse response = new SupplierResponse();
                response.setEmail(supplier.get().getEmail());
                response.setId(supplier.get().getId());
                return new ResponseEntity<>(response, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("No supplier found", HttpStatus.NOT_FOUND);
            }
        } catch (Exception exception) {
            return new ResponseEntity<>("Error retrieving supplier information", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
