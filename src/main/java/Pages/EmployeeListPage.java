package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeeListPage {
	    WebDriver driver;

	    public EmployeeListPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
	    WebElement employeeNameSearchBox;

	    @FindBy(xpath = "//button[@type='submit']")
	    WebElement searchButton;

	    @FindBy(xpath = "//div[@role='row' and .//div[text()='Bharathi']]")
	    WebElement resultName;

	    public void searchEmployee(String name) {
	        employeeNameSearchBox.sendKeys(name);
	        searchButton.click();
	    }

	    public boolean isEmployeeDisplayed() {
	        return resultName.isDisplayed();
	    }

}
