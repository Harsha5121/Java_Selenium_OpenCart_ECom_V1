package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogOutPage extends BasePage {


	public LogOutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		
	}

//locators

@FindBy(xpath="//a[normalize-space()='Continue']") WebElement btn_continue;

	
	
	
//actions
	private WebDriverWait getWait() 
	{
	    return new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	
	
	public void clickContinueButton()
	
	
	{
	getWait().until(ExpectedConditions.visibilityOf(btn_continue));
	getWait().until(ExpectedConditions.elementToBeClickable(btn_continue));
	btn_continue.click();
	}
	
}
