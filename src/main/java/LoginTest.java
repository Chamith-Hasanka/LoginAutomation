import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) {

        // Open Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open login page
        driver.get("https://www.saucedemo.com/");

        // Maximize window
        driver.manage().window().maximize();

        // Find username field and enter username
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("standard_user");

        // Find password field and enter password
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("secret_sauce");

        // Find login button and click
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        // Verify login success
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("inventory")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }

        // Close browser
        //driver.quit();
    }
}

