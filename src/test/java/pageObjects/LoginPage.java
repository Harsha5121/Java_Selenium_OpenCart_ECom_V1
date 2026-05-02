package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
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
		
		
		
		
		//actions
		

public void EnterUserName(String loginusername)

	{
	txt_input_loginusername.isDisplayed();
	txt_input_loginusername.sendKeys(loginusername);
	}
	    
public void EnterPassword(String loginpassword)

	{
	txt_input_loginpassword.isDisplayed();
	txt_input_loginpassword.sendKeys(loginpassword);
	}	    
	    
public void Click_Loginbutton()
	
	{
	btn_loginbutton.isDisplayed();
	btn_loginbutton.click();
	}	 


public void IsWarningVisible()

	{
	boolean warn_check = txt_loginfailwarning.isDisplayed();	
	if	(warn_check=true)
	{
		System.out.println("Login Failed with given creds");
	}
	
	else 
	{
		System.out.println("Login Passed with given creds");
	}
	}	 



	    
	}
