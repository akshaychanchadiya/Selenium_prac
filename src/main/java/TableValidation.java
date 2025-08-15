import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableValidation {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com/webtables");
        String age = driver.findElement(By.xpath("//div[@class='rt-tr-group'][.//div[text()='Cierra']]//div[@class='rt-td'][3]")).getText();
        System.out.println(age);

        driver.quit();
    }
}
