package com.ticketBooking.userProfile.Config;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Base64;

@Component
public class PasswordUtil {

    private static final SecureRandom secureRandom = new SecureRandom();

    public static String generateRandomPassword() {
        byte[] randomBytes = new byte[16]; // 128-bit
        secureRandom.nextBytes(randomBytes);
        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(randomBytes);
    }
}
