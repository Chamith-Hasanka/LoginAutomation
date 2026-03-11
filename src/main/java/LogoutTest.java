import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            // Login
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            // Wait until menu button is clickable, then click
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("react-burger-menu-btn"))).click();

            // Wait until logout link is clickable, then click
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("logout_sidebar_link"))).click();

            // Validate logout by waiting for login button again
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("login-button")));

            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.equals("https://www.saucedemo.com/")) {
                System.out.println("Logout Test Passed");
            } else {
                System.out.println("Logout Test Failed");
                System.out.println("Current URL: " + currentUrl);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}