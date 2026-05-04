package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


	
	
	public class LoginPage extends BasePage {


		



		public LoginPage(WebDriver driver) {
			super(driver);
			// TODO Auto-generated constructor stub
		}

	    
		//locators
		


@FindBy(xpath="//input[@id='input-email']") WebElement txt_input_loginusername;

@FindBy(xpath="//input[@id='input-password']")WebElement txt_input_loginpassword;

@FindBy(xpath="//input[@value='Login']") WebElement btn_loginbutton;

@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")  WebElement txt_loginfailwarning;
		

@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")  WebElement txt_forgotpasswordresetinfo;
		
@FindBy(xpath="//div[@class='form-group']//a[normalize-space()='Forgotten Password']")  WebElement link_forgotpasswordlink;




		//actions

private WebDriverWait getWait() 
{
    return new WebDriverWait(driver, Duration.ofSeconds(10));
}
		

public void enterUserName(String loginusername)

	{
	getWait().until(ExpectedConditions.visibilityOf(txt_input_loginusername));
	txt_input_loginusername.sendKeys(loginusername);
	}
	    
public void enterPassword(String loginpassword)

	{
	getWait().until(ExpectedConditions.visibilityOf(txt_input_loginpassword));

	txt_input_loginpassword.sendKeys(loginpassword);
	}	    
	    
public void clickLoginButton()
	
	{
	getWait().until(ExpectedConditions.elementToBeClickable(btn_loginbutton));
	getWait().until(ExpectedConditions.visibilityOf(btn_loginbutton));

	btn_loginbutton.click();
	}	 


public boolean isWarningVisible()

	{
		getWait().until(ExpectedConditions.visibilityOf(txt_loginfailwarning));
		return (txt_loginfailwarning.isDisplayed());
	}


public String invalidLoginErrorWarning()
	
	{
	getWait().until(ExpectedConditions.visibilityOf(txt_loginfailwarning));
	return (txt_loginfailwarning.getText());
	}	 



public void clickForgotPasswordLink()

	{
	getWait().until(ExpectedConditions.elementToBeClickable(link_forgotpasswordlink));
	getWait().until(ExpectedConditions.visibilityOf(link_forgotpasswordlink));
	
	link_forgotpasswordlink.click();
	}	
	

public boolean isForgotPasswordResetWarningVisible()

{
getWait().until(ExpectedConditions.visibilityOf(txt_forgotpasswordresetinfo));
return (txt_forgotpasswordresetinfo.isDisplayed());
}


public String txtForgotPasswordResetWarningMessage()

{
getWait().until(ExpectedConditions.visibilityOf(txt_forgotpasswordresetinfo));
return (txt_forgotpasswordresetinfo.getText());
}	

}

	    

