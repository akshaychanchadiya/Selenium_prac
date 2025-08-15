import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com/checkbox");

        WebElement checkbox = driver.findElement(By.cssSelector(".rct-icon.rct-icon-uncheck"));

        if(checkbox.isDisplayed() && checkbox.isEnabled()) {
            checkbox.click();

            WebElement checkIcon = driver.findElement(By.cssSelector(".rct-icon.rct-icon-check"));
            String iconClass = checkIcon.getAttribute("class");

            if(iconClass.contains("rct-icon-check")) {
                System.out.println("Checkbox is selected");
            }

            else  {
                System.out.println("checkbox is not selected");
            }

        }
    }
}
