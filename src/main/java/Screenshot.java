import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class Screenshot {

    WebDriver driver;

    @Before
    public void srtUp()
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void failTest() throws IOException {
        driver.get("https://www.instagram.com/");
        try {
            driver.findElement(By.id("qqqqq")); // Will fail
        } catch (Exception e) {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File("SS.png"));
            System.out.println("Screenshot taken due to failure.");
            throw e; // rethrow so test still fails
        }
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
