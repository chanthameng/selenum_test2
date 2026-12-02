package org.example.test;

import org.apache.logging.log4j.LogManager;   // NEW
import org.apache.logging.log4j.Logger;       // NEW
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;        // NEW
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InventoryTest {
    private static final Logger log = LogManager.getLogger(InventoryTest.class); // NEW
    private static final String BASE = "https://www.saucedemo.com";
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp(TestInfo testInfo) {                                   // NEW: TestInfo
        log.info("===== START: {} =====", testInfo.getDisplayName()); // NEW
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        if (driver != null) driver.quit();
        log.info("===== END: {} =====", testInfo.getDisplayName());   // NEW
    }

    private void login(String user, String password) {
        log.info("Login with user: {}", user);                        // NEW
        driver.get(BASE);
        driver.findElement(By.id("user-name")).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        log.info("Login success, URL: {}", driver.getCurrentUrl());   // NEW
    }

    private List<String> getNames() {
//        find element by id and loop all product and keep in the List, and then return those product name
        List<String> names = driver.findElements(By.className("inventory_item_name"))
                .stream().map(WebElement::getText).collect(Collectors.toList());
        log.debug("Product names: {}", names);                        // NEW
        return names;
    }

    // ---------- Tests ----------

    @Test
    @DisplayName("TC01 - Inventory page requires login")
    void requiresLogin() {
        driver.get(BASE + "/inventory.html");
        String error = driver.findElement(By.cssSelector("[data-test='error']")).getText();
        log.info("Error message: {}", error);                         // NEW
        assertTrue(error.contains("when you are logged in"));
    }

    @Test
    @DisplayName("TC02 - Page loads with 6 products")
    void pageLoads() {
        login("standard_user", "secret_sauce");
        assertTrue(driver.getCurrentUrl().contains("/inventory.html"));
        assertEquals("Products", driver.findElement(By.className("title")).getText());
        assertEquals(6, getNames().size());   // FIXED: was 7
    }
}