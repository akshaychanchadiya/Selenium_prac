import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fileUpload {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/upload");
        driver.findElement(By.id("file-upload")).sendKeys("E:\\Akshay Personal\\Akshay Resume\\Profile_Photo2.JPG");
        driver.findElement(By.id("file-submit")).click();

        WebElement uploadMsg = driver.findElement(By.tagName("h3"));

        if (uploadMsg.getText().contentEquals("File Uploaded!")) {
            System.out.println("File Uploaded Successfully");
        }
        else {
            System.out.println("File Uploaded Failed");
        }
        driver.quit();
    }
}
