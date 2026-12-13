package com.demo.selenium.tests;

import com.demo.selenium.pages.LoginPage;
import com.demo.selenium.pages.ProductPage;
import com.demo.selenium.ScreenshotSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductTest {
    private static final String BASE_URL = "http://localhost:8080";
    private WebDriver driver;
    private ProductPage productPage;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        loginPage.login("admin", "Admin@123");
        productPage = new ProductPage(driver);
        productPage.waitForTableReady();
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
    void testThemSanPhamMoi() { // TC_SE_05
        productPage.addProduct("SP900", "San pham Selenium", "150000", "10", "Test");

        assertEquals("Them san pham thanh cong!", productPage.getSuccessMessage());
        assertTrue(productPage.isProductInTable("SP900"));
    }

    @Test
    void testSuaSanPham() { // TC_SE_06
        productPage.editPriceByCode("SP001", "999000");

        if (productPage.isErrorDisplayed()) {
            org.junit.jupiter.api.Assertions.fail("Loi khi sua san pham: " + productPage.getErrorMessage());
        }
        assertEquals("Cap nhat san pham thanh cong!", productPage.getSuccessMessage());
    }

    @Test
    void testXoaSanPham() { // TC_SE_07
        productPage.addProduct("SP901", "San pham se xoa", "100000", "5", "Test");
        productPage.deleteByCode("SP901");

        assertEquals("Xoa san pham thanh cong!", productPage.getSuccessMessage());
    }

    @Test
    void testTimKiemSanPham() { // TC_SE_08
        productPage.search("SP001");

        assertTrue(productPage.isProductInTable("SP001"));
    }
}
