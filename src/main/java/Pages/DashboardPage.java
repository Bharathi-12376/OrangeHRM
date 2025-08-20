package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

	public class DashboardPage {
	    WebDriver driver;

	    public DashboardPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath = "//span[text()='PIM']")
	    WebElement pimMenu;

	    @FindBy(xpath = "//a[normalize-space()='Add Employee']")
	    WebElement addEmployeeOption;
	    
	    @FindBy(xpath = "//a[normalize-space()='Employee List']")
	    WebElement employeeListOption;

	    public void navigateToAddEmployee() {
	        pimMenu.click();
	        addEmployeeOption.click();
	    }
	        
	        public void navigateToEmployeeList() {
	        	 pimMenu.click();	
	            employeeListOption.click();
	    }       
}
