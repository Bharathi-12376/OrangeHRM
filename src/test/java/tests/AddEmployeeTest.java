package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import Pages.LoginPage;
import Pages.DashboardPage;
import Pages.AddEmployeePage;

import java.time.Duration;

public class AddEmployeeTest {

    WebDriver driver;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    AddEmployeePage addEmployeePage;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Step 1: Login
        loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        // Step 2: Go to Add Employee page
        dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToAddEmployee();
    }

    @Test
    public void addEmployeeTest() {
        // Step 3: Add Employee
        addEmployeePage = new AddEmployeePage(driver);
        addEmployeePage.addEmployee("Vasanth", "U");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Personal Details']")));


        // Step 4: Validation - check if we landed on employee profile page
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl); // for debug
        Assert.assertTrue(currentUrl.contains("pim/viewPersonalDetails"), "Employee was not added successfully!");
    }
    }

    /*@AfterMethod
    public void tearDown() {
        driver.quit();
    }*/


