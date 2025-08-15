import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPagePOM {

    WebDriver driver;
    LoginPage loginPage;

    @Before
    public void setup()
    {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/login");

        loginPage = new LoginPage(driver);
    }

    @Test
    public void testValidLogin()
    {
        loginPage.login("elishag", "Elisha@123");
    }

    @After
    public void teardown()
    {
        driver.quit();
    }
}
