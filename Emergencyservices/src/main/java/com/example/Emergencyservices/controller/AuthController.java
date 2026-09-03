package com.example.Emergencyservices.controller;

import com.example.Emergencyservices.config.JwtUtil;
import com.example.Emergencyservices.model.JwtResponse;
import com.example.Emergencyservices.model.LoginRequest;
import com.example.Emergencyservices.model.User;
import com.example.Emergencyservices.service.UserService;
import com.example.Emergencyservices.util.ApiRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {


@Autowired
private UserService userService;

@Autowired
private JwtUtil jwtUtil;

@PostMapping("/register")
public ResponseEntity<User> register(@RequestBody User user) {
    User registeredUser = userService.register(user);
    return ResponseEntity.ok(registeredUser);
}

@PostMapping("/login")
public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest loginRequest) {
    User user = userService.login(loginRequest.getEmail(), loginRequest.getPassword());

    String token = jwtUtil.generateToken(user.getEmail());

    JwtResponse response = new JwtResponse(
        token,
        user.getEmail(),
        user.getName(),
        ApiRole.toApiString(user.getRole())
    );

    return ResponseEntity.ok(response);
}

@GetMapping("/test")
public String test() {
    return "Protected API working ✅";
}


}
