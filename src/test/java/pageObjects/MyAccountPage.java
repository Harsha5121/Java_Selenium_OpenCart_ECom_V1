package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

	
	public class MyAccountPage extends BasePage {

		public MyAccountPage(WebDriver driver) {
			super(driver);
			// TODO Auto-generated constructor stub
		}

		
		
		//locators
		

@FindBy(xpath="//h2[normalize-space()='My Account']") WebElement txt_myAccount;
@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']") WebElement btn_logoutbutton;



//actions

	
	public boolean IsMyAccountVisisble()
		{		
		
		try
		{
		return (txt_myAccount.isDisplayed());
		}
		
		catch (Exception e)
		{
			return false;
		}
	
		}
	
	
	public void ClickLogout()
	
		{
		try {
		btn_logoutbutton.click();
		}
		
		catch (Exception e)
		{
			
		}
		
		
		
		}
	
	
}
