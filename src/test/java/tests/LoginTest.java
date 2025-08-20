package tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Pages.LoginPage;
import org.openqa.selenium.chrome.ChromeDriver;


public class LoginTest {

    WebDriver driver;
    LoginPage loginpage;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver(); // ✅ Initialize driver first
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginpage = new LoginPage(driver);
    }

    @Test
    public void validLoginTest() {
        loginpage.login("Admin", "admin123");

        // Verify if Dashboard is displayed
        String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Login failed or Dashboard URL mismatch");
    }

   /* @AfterMethod
    public void tearDown() {
        driver.quit();
    }*/
}
