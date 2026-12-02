import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BasicJUnitSele {
    static WebDriver webDriver;
    static WebDriverWait wait;

    @BeforeAll
    static void setUp() {
//        turn off pw service,pw manager
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);


        webDriver = new ChromeDriver(options);
        wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
    }

    @BeforeEach
    void openLogin() {
        webDriver.get("https://the-internet.herokuapp.com/login");
    }

    @AfterEach
    void cleanUp() {
        webDriver.manage().deleteAllCookies();   // logs out by removing the session
    }

    @Test
    @DisplayName("Valid login shows secure area")
    void validLogin() {
        webDriver.findElement(By.id("username")).sendKeys("tomsmith");
        webDriver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        webDriver.findElement(By.cssSelector("button[type='submit']")).click();
        String msg = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.id("flash"))).getText();

        assertTrue(msg.contains("You logged into a secure area"));
    }

    @Test
    @DisplayName("Wrong password shows error")
    void invalidLogin() throws InterruptedException {
        webDriver.findElement(By.id("username")).sendKeys("tomsmith");
        webDriver.findElement(By.id("password")).sendKeys("wrong");
        webDriver.findElement(By.cssSelector("button[type='submit']")).click();
        String msg = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.id("flash"))).getText();

        assertTrue(msg.contains("Your password is invalid"));
    }

    @AfterAll
    static void tearDown() {
        if (webDriver != null) webDriver.quit();
    }
}

