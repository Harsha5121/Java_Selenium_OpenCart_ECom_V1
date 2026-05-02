package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

	
	
//Locators
	
		@FindBy(xpath="//a[normalize-space()='Qafox.com']")
		WebElement page_logo;
		
		@FindBy(xpath="//a[@title='My Account']")
		WebElement my_acct;
		
		@FindBy(xpath="//a[normalize-space()='Register']")
		WebElement reg_link;
		
		@FindBy(xpath="//a[normalize-space()='Login']")
		WebElement login_link;


//Actions

		public void validateHomePage()
		
		{
			page_logo.isDisplayed();
		}
		
		public void clickMyAccount()
		{
			my_acct.click();
		}
			
		public void clickRegLink()
		{
			reg_link.click();
		}	
			
		public void clickLoginLink()
		{
			login_link.click();
		}	



}
