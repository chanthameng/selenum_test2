import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FirstTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://the-internet.herokuapp.com/login");

            driver.findElement(By.id("username")).sendKeys("tomsmith");
            driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");

            driver.findElement(By.cssSelector("button[type='submit']")).click();

//          After clicking Login, the website needs some time to process the request and display the result.
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

//            wait 10second until the visibility of element with id flash and get text from that elememnt
            String msg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")))
                    .getText();

            System.out.println("Result: " + msg);


        }finally {
//            driver.quit(); // always close the browser, even if something fails
        }
    }
}
