package com.demo.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void waitForTableReady() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("product-table")));
    }

    public void addProduct(String code, String name, String price, String quantity, String category) {
        driver.findElement(By.id("product-code")).sendKeys(code);
        driver.findElement(By.id("product-name")).sendKeys(name);
        driver.findElement(By.id("product-price")).sendKeys(price);
        driver.findElement(By.id("product-quantity")).sendKeys(quantity);
        driver.findElement(By.id("product-category")).sendKeys(category);
        driver.findElement(By.id("btn-save")).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(By.id("success-msg")),
                ExpectedConditions.presenceOfElementLocated(By.id("error-msg"))
        ));
    }

    public void editPriceByCode(String code, String newPrice) {
        findRowByCode(code).findElement(By.cssSelector("a[id^='btn-edit-']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("product-price")));
        WebElement priceField = driver.findElement(By.id("product-price"));
        priceField.clear();
        priceField.sendKeys(newPrice);
        driver.findElement(By.id("btn-save")).click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(By.id("success-msg")),
                ExpectedConditions.presenceOfElementLocated(By.id("error-msg"))
        ));
    }

    public boolean isErrorDisplayed() {
        return !driver.findElements(By.id("error-msg")).isEmpty();
    }

    public String getErrorMessage() {
        return driver.findElement(By.id("error-msg")).getText();
    }

    public void deleteByCode(String code) {
        findRowByCode(code).findElement(By.cssSelector("a[id^='btn-delete-']")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("success-msg")));
    }

    public void search(String keyword) {
        WebElement currentTable = driver.findElement(By.id("product-table"));
        WebElement box = driver.findElement(By.id("search-input"));
        box.clear();
        box.sendKeys(keyword);
        driver.findElement(By.id("btn-search")).click();
        wait.until(ExpectedConditions.stalenessOf(currentTable));
        waitForTableReady();
    }

    public String getSuccessMessage() {
        return driver.findElement(By.id("success-msg")).getText();
    }

    public boolean isProductInTable(String code) {
        return driver.findElement(By.id("product-table")).getText().contains(code);
    }

    private WebElement findRowByCode(String code) {
        List<WebElement> rows = driver.findElements(By.cssSelector("#product-table tbody tr"));
        for (WebElement row : rows) {
            if (row.getText().contains(code)) {
                return row;
            }
        }
        throw new NoSuchElementException("Khong tim thay san pham co ma: " + code);
    }
}
