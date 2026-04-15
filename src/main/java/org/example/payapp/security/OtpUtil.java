package org.example.payapp.security;

public class OtpUtil {

    public static String generateOtp() {
        int otp = (int)(Math.random() * 9000) + 1000;
        return String.valueOf(otp);
    }
}