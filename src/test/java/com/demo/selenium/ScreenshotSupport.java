package com.demo.selenium;

import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class ScreenshotSupport {
    private ScreenshotSupport() {
    }

    public static void capture(WebDriver driver, TestInfo testInfo) {
        if (driver == null) {
            return;
        }

        try {
            Path directory = Path.of("target", "selenium-screenshots");
            Files.createDirectories(directory);
            String className = testInfo.getTestClass().map(Class::getSimpleName).orElse("SeleniumTest");
            String methodName = testInfo.getTestMethod().map(Method::getName).orElse("unknown");
            Path destination = directory.resolve(className + "-" + methodName + ".png");
            Path source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException | WebDriverException e) {
            System.err.println("Khong the chup anh Selenium: " + e.getMessage());
        }
    }
}
