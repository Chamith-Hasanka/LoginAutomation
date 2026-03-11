import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvalidLoginTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        driver.manage().window().maximize();

        driver.findElement(By.id("user-name")).sendKeys("wrong_user");

        driver.findElement(By.id("password")).sendKeys("wrong_password");

        driver.findElement(By.id("login-button")).click();

        String error = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();

        if(error.contains("Username and password")) {
            System.out.println("Invalid Login Test Passed");
        } else {
            System.out.println("Invalid Login Test Failed");
        }

        //driver.quit();
    }
}