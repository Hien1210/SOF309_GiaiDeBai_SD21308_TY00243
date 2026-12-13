package com.demo.selenium.tests;

import com.demo.selenium.pages.RegisterPage;
import com.demo.selenium.ScreenshotSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterTest {
    private static final String BASE_URL = "http://localhost:8080";
    private WebDriver driver;
    private RegisterPage registerPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        registerPage = new RegisterPage(driver);
        registerPage.open(BASE_URL);
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        if (driver != null) {
            try {
                ScreenshotSupport.capture(driver, testInfo);
            } finally {
                driver.quit();
            }
        }
    }

    @Test
    void testDangKyThanhCong() { // TC_SE_01
        String uniqueUser = "seluser" + System.currentTimeMillis();
        registerPage.register(uniqueUser, uniqueUser + "@mail.com", "Abc123", "Abc123");

        assertTrue(driver.getCurrentUrl().contains("/login?registered=true"));
    }

    @Test
    void testDangKyTrungUsername() { // TC_SE_02
        registerPage.register("admin", "trung@mail.com", "Abc123", "Abc123");

        assertTrue(registerPage.isErrorDisplayed());
    }
}
