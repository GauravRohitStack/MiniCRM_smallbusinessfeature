package com.jbm.minicrm.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jbm.minicrm.app.model.User;
import com.jbm.minicrm.app.security.JwtUtil;
import com.jbm.minicrm.app.service.UserService;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    // Register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        User savedUser = userService.register(user);
        return ResponseEntity.ok(savedUser);
    }

    // Login
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User loginRequest) {
        Optional<User> userOptional = userService.findByEmail(loginRequest.getEmail());
        if(userOptional.isEmpty()) {
            return ResponseEntity.badRequest().body("User not found");
        } 

        User user = userOptional.get();
        if(!userService.checkPassword(user, loginRequest.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return ResponseEntity.ok(token);
    }
    
    
    
    
    
    
    
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody User loginRequest) {
//
//        // 1️⃣ Find user by email
//        Optional<User> userOptional = userService.findByEmail(loginRequest.getEmail());
//        if (userOptional.isEmpty()) {
//            return ResponseEntity
//                    .status(HttpStatus.UNAUTHORIZED)
//                    .body(new ApiResponse(false, "User not found", null));
//        }
//
//        User user = userOptional.get();
//
//        // 2️⃣ Check password
//        if (!userService.checkPassword(user, loginRequest.getPassword())) {
//            return ResponseEntity
//                    .status(HttpStatus.UNAUTHORIZED)
//                    .body(new ApiResponse(false, "Invalid password", null));
//        }
//
//        // 3️⃣ Generate JWT token
//        String token = jwtUtil.generateToken(user.getEmail());
//
//        // 4️⃣ Return structured response
//        return ResponseEntity.ok(
//                new ApiResponse(true, "Login successful", token)
//        );
//    }
//    
    
    
    
}