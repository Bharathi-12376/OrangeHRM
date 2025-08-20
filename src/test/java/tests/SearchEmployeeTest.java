package tests;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.AddEmployeePage;
import Pages.DashboardPage;
import Pages.EmployeeListPage;
import Pages.LoginPage;
import dev.failsafe.internal.util.Assert;

public class SearchEmployeeTest {


    WebDriver driver;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    AddEmployeePage addemployeepage;
    EmployeeListPage employeeListPage;

    @BeforeMethod
    public void setup() {
       
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToAddEmployee();
        
        AddEmployeePage addemployeepage = new AddEmployeePage(driver);
        addemployeepage.addEmployee("Vasanth", "U");
        
        dashboardPage.navigateToEmployeeList();

        employeeListPage = new EmployeeListPage(driver);
    }

    @Test
    public void searchEmployeeTest() {
        employeeListPage.searchEmployee("Vasanth U");
      
        
}
}
