package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

	
	public class MyAccountPage extends BasePage {

		public MyAccountPage(WebDriver driver) {
			super(driver);
			// TODO Auto-generated constructor stub
		}

		
		
		//locators
		

@FindBy(xpath="//h2[normalize-space()='My Account']") WebElement txt_myAccount;
@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']") WebElement btn_logoutbutton;



//actions

		private WebDriverWait getWait() 
		{
		    return new WebDriverWait(driver, Duration.ofSeconds(10));
		}
		
	public boolean isMyAccountVisisble()
		{		
		getWait().until(ExpectedConditions.visibilityOf(txt_myAccount));
		return (txt_myAccount.isDisplayed());
		}
		
	
	public String loginMessage()
		{		
		getWait().until(ExpectedConditions.visibilityOf(txt_myAccount));
		return (txt_myAccount.getText());
		}
	
	public void ClickLogout()
	
	
		{
		try {
		getWait().until(ExpectedConditions.visibilityOf(btn_logoutbutton));
		getWait().until(ExpectedConditions.elementToBeClickable(btn_logoutbutton));
		btn_logoutbutton.click();
		}
		
		catch (Exception e)
		{
			
		}
		
		
		
		}
	
	
}
