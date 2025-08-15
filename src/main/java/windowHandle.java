import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class windowHandle {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/windows");
        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();

        Set<String> allWindows = driver.getWindowHandles();

        for(String windowHandle : allWindows){
            if(!windowHandle.equals(parentWindow)){
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        System.out.println("The new window " + driver.getTitle());
        driver.close();
        driver.switchTo().window(parentWindow);
        System.out.println("Back to parent window " + driver.getTitle());
        driver.quit();
    }
}
