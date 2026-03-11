import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ErrorValidationTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        // Enter wrong username
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");

        // Enter wrong password
        driver.findElement(By.id("password")).sendKeys("wrong_password");

        // Click login
        driver.findElement(By.id("login-button")).click();

        // Get error message
        String actualError = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        String expectedError = "Epic sadface: Username and password do not match any user in this service";

        // Validation
        if (actualError.equals(expectedError)) {
            System.out.println("Test Passed - Error message is correct");
        } else {
            System.out.println("Test Failed");
            System.out.println("Actual Error: " + actualError);
        }

        //driver.quit();
    }
}