import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://demoqa.com/login");

        driver.findElement(By.cssSelector("#userName")).sendKeys("elishag");
        driver.findElement(By.cssSelector("#password")).sendKeys("Elisha@123");
        driver.findElement(By.cssSelector("#login")).click();

        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.contains("profile")) {
            System.out.println("✅ Login successful");
        }
        else {
            System.out.println("❌ Login failed");
        }
        driver.quit();

    }
}
