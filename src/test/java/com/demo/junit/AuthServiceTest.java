package com.demo.junit;

import com.demo.model.User;
import com.demo.repository.DataStore;
import com.demo.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {
    private AuthService authService;

    @BeforeEach
    void setUp() {
        DataStore.getInstance().reset(); // TC_JU_01
        authService = new AuthService();
    }

    @Test
    void testLoginHopLe() { // TC_JU_01
        User user = authService.login("admin", "Admin@123");
        assertEquals("admin", user.getUsername());
    }

    @Test
    void testLoginUsernameRong() { // TC_JU_02
        assertThrows(IllegalArgumentException.class,
                () -> authService.login("", "Admin@123"));
    }

    @Test
    void testLoginTaiKhoanBiKhoa() { // TC_JU_03
        IllegalStateException ex = assertThrows(IllegalStateException.class,
                () -> authService.login("lockeduser", "Lock@123"));
        assertEquals("Tai khoan da bi khoa", ex.getMessage());
    }

    @Test
    void testPasswordBienDuoiHopLe() { // TC_JU_04
        assertTrue(authService.isValidPassword("Abc123"));
    }
}
