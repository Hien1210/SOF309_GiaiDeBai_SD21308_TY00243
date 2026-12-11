package com.demo.selenium.tests;

import com.demo.selenium.pages.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {
    private static final String BASE_URL = "http://localhost:8080";
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void testLoginThanhCong() { // TC_SE_03
        loginPage.login("admin", "Admin@123");

        assertTrue(driver.getCurrentUrl().endsWith("/products"));
    }

    @Test
    void testLoginSaiMatKhau() { // TC_SE_04
        loginPage.login("admin", "SaiRoi");

        assertTrue(loginPage.isErrorDisplayed());
    }
}
