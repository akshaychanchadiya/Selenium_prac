import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class fileDownload {

    public static void main(String[] args) throws InterruptedException {

        String downloadPath = System.getProperty("user.dir")+"\\Downloads\\";

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/download");

        driver.findElement(By.linkText("bb.txt")).click();
        Thread.sleep(3000);

        File file = new File(downloadPath+"bb.txt");
        if(file.exists()){
            System.out.println("File exists");
        }
        else{
            System.out.println("File doesn't exists");
        }

        driver.quit();


    }
}
