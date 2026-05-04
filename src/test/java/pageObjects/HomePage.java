package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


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


		private WebDriverWait getWait() 
		{
		    return new WebDriverWait(driver, Duration.ofSeconds(10));
		}
		
		public void validateHomePage()
		
		{
			getWait().until(ExpectedConditions.visibilityOf(page_logo));
			page_logo.isDisplayed();
		}
		
		public void clickMyAccount()
		{
			getWait().until(ExpectedConditions.visibilityOf(my_acct));
			getWait().until(ExpectedConditions.elementToBeClickable(my_acct));
			my_acct.click();
		}
			
		public void clickRegLink()
		{
			getWait().until(ExpectedConditions.visibilityOf(reg_link));
			getWait().until(ExpectedConditions.elementToBeClickable(reg_link));
			reg_link.click();
		}	
			
		public void clickLoginLink()
		
		{
			getWait().until(ExpectedConditions.visibilityOf(login_link));
			getWait().until(ExpectedConditions.elementToBeClickable(login_link));
			login_link.click();
		}	

	public boolean isLoginLinkVisisble()
			
		{
			getWait().until(ExpectedConditions.visibilityOf(login_link));
			return (login_link.isDisplayed());	
		}

}
