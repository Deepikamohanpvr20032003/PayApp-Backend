package org.example.payapp.controller;

import org.example.payapp.model.User;
import org.example.payapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    // 1. Register
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.register(user);
    }

    // 2. Verify OTP
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String mobile,
                            @RequestParam String otp) {
        return userService.verifyOtp(mobile, otp);
    }

    // 3. Login (JWT)
    @PostMapping("/login")
    public String login(@RequestParam String mobile,
                        @RequestParam String password) {

        return userService.login(mobile, password);
    }

    //  MOBILE ONLY LOGIN
    @PostMapping("/login/mobile")
    public String loginMobile(@RequestParam String mobile) {
        return userService.login(mobile);
    }
}