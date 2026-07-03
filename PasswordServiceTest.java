package com.example.week14;

import com.example.week14.service.PasswordService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PasswordServiceTest {

    @Autowired
    private PasswordService passwordService;

    @Test
    void passwordShouldBeHashedAndVerified() {
        String rawPassword = "StrongPassword@123";
        String hash = passwordService.hashPassword(rawPassword);

        assertNotEquals(rawPassword, hash);
        assertTrue(passwordService.verifyPassword(rawPassword, hash));
        assertFalse(passwordService.verifyPassword("WrongPassword", hash));
    }
}
