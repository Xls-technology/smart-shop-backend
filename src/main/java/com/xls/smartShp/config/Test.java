package com.xls.smartShp.config;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Test {
    public static void main(String[] args) {

        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        String hash = encoder.encode("123");

        System.out.println("BCrypt Hash: " + hash);

        System.out.println(
                "Password Match: " + encoder.matches("123", hash)
        );
    }
}
