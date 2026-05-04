package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


	
	
	public class ForgotPasswordPage extends BasePage {


		public ForgotPasswordPage(WebDriver driver) {
			super(driver);
			// TODO Auto-generated constructor stub
			
		}

//locators

@FindBy(xpath="//input[@id='input-email']") WebElement txt_input_emailaddress;
@FindBy(xpath="//input[@value='Continue']") WebElement btn_continue;
@FindBy(xpath="//h1[normalize-space()='Forgot Your Password?']") WebElement forgotpasswordmessage;
@FindBy(xpath="//a[normalize-space()='Back']") WebElement btn_back;
		
		
		
		
//actions
private WebDriverWait getWait() 
	{
	    return new WebDriverWait(driver, Duration.ofSeconds(10));
	}

public void enterEmailAddress(String emailaddress)
	
	{
	getWait().until(ExpectedConditions.visibilityOf(txt_input_emailaddress));
	txt_input_emailaddress.sendKeys(emailaddress);
	}	



public boolean isForgotPasswordMessageVisible()

	{

	getWait().until(ExpectedConditions.visibilityOf(forgotpasswordmessage));
	return (forgotpasswordmessage.isDisplayed());
	}	



public void clickContinueButton()

{
getWait().until(ExpectedConditions.elementToBeClickable(btn_continue));
getWait().until(ExpectedConditions.visibilityOf(btn_continue));

btn_continue.click();
}	

public void clickBackButton()

{
getWait().until(ExpectedConditions.elementToBeClickable(btn_back));
getWait().until(ExpectedConditions.visibilityOf(btn_back));

btn_back.click();
}			
		

	
	
	
	
}
