import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AsserionExtentReport {

    String path = System.getProperty("user.dir") + "\\reports\\report.html";

    WebDriver driver;
    ExtentReports extent;
    ExtentTest test;

    @Before
    public void setupReport (){
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        extent = new ExtentReports();
        extent.attachReporter(reporter);

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void titleTest() {
        test = extent.createTest("Google Title Test");

        driver.get("https://www.google.com/");
        String title = driver.getTitle();

        Assert.assertEquals("Google", title);
        test.pass("Title matched successfully!");

        driver.quit();
        extent.flush();

    }
}
