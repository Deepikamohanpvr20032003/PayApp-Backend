package org.example.payapp.service;

import org.example.payapp.model.Account;
import org.example.payapp.model.User;
import org.example.payapp.repository.AccountRepository;
import org.example.payapp.repository.UserRepository;
import org.example.payapp.security.JwtUtil;
import org.example.payapp.security.OtpUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private OtpService otpService;

    //  REGISTER USER
    public String register(User user) {

        user.setStatus("PENDING");

        String otp = OtpUtil.generateOtp();
        user.setOtp(otp);

        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        userRepo.save(user);

        System.out.println("OTP for " + user.getMobile() + " is: " + otp);

        otpService.sendOtp(user.getMobile(), otp);

        return "User registered. OTP sent successfully";
    }

    // VERIFY OTP
    public String verifyOtp(String mobile, String otp) {

        User user = userRepo.findByMobile(mobile)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getOtp() == null || user.getOtpExpiry() == null) {
            return "OTP not generated";
        }

        if (user.getOtpExpiry().isBefore(LocalDateTime.now())) {
            return "OTP expired";
        }

        if (!user.getOtp().equals(otp)) {
            return "Invalid OTP";
        }

        user.setStatus("ACTIVE");

        user.setOtp(null);
        user.setOtpExpiry(null);

        userRepo.save(user);

        accountRepo.findByMobile(mobile).ifPresentOrElse(
                acc -> {},
                () -> {
                    Account acc = new Account();
                    acc.setMobile(mobile);
                    acc.setBalance(1000);
                    accountRepo.save(acc);
                }
        );

        return "User verified successfully";
    }

    // LOGIN WITH PASSWORD
    public String login(String mobile, String password) {

        if (password == null || password.isEmpty()) {
            return "Password is required";
        }

        User user = userRepo.findByMobile(mobile)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!"ACTIVE".equals(user.getStatus())) {
            return "User not verified";
        }

        if (user.getPassword().equals(password)) {
            return JwtUtil.generateToken(mobile);
        }

        return "Invalid credentials";
    }

    //  LOGIN MOBILE ONLY
    public String login(String mobile) {

        if (mobile == null || mobile.isEmpty()) {
            return "Mobile is required";
        }

        User user = userRepo.findByMobile(mobile)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!"ACTIVE".equals(user.getStatus())) {
            return "User not verified";
        }

        return JwtUtil.generateToken(mobile);
    }
}