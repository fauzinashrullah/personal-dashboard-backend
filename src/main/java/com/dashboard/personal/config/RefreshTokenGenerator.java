package com.dashboard.personal.config;

import java.security.SecureRandom;
import java.util.Base64;

public class RefreshTokenGenerator {
    
    private static final SecureRandom SECURE_RANDOM =
        new SecureRandom();

    public static String generate(){
        byte[] bytes = new byte[32];

        SECURE_RANDOM.nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }
}
