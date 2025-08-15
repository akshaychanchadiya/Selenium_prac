import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectDropdown {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/select-menu");

        driver.findElement(By.id("selectOne")).click();
        driver.findElement(By.cssSelector("#withOptGroup")).click();

       WebElement input = driver.findElement(By.cssSelector("#react-select-2-input"));
       input.sendKeys("Group 1, option 1");
       input.sendKeys(Keys.ENTER);


    }
}
