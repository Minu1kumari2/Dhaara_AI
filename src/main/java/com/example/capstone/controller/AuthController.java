package com.example.capstone.controller;



import com.example.capstone.entity.user;
import com.example.capstone.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin // allows frontend (UI) to call APIs
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<user> signup(@RequestBody user user) {
        return ResponseEntity.ok(userService.signup(user));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody user user) {
        user loggedIn = userService.login(user.getEmail(), user.getPassword());
        return ResponseEntity.ok("Welcome " + loggedIn.getFullName() + "! Login successful.");
    }
}
