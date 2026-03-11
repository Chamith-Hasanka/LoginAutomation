import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FormSubmissionTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.saucedemo.com/");
            System.out.println("Browser opened successfully");

            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.contains("inventory")) {
                System.out.println("Login Form Submission Passed");
            } else {
                System.out.println("Login Form Submission Failed");
            }

        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        } finally {
            //driver.quit();
        }
    }
}