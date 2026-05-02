package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	//Constructor
		
		public RegistrationPage(WebDriver driver)
		{
			super(driver);	
		}
		 

		
	//Locators

		@FindBy(xpath="//h1[normalize-space()='Register Account']") 
		WebElement registerAccount;
		
		@FindBy(xpath="//input[@id='input-firstname']") 
		WebElement input_firstName;
		
		@FindBy(xpath="//input[@id='input-lastname']")  
		WebElement input_lastName;
		
		@FindBy(xpath="//input[@id='input-email']") 
		WebElement input_eMail;
		
		@FindBy(xpath="//input[@id='input-telephone']") 
		WebElement input_telephone;
		
		@FindBy(xpath="//input[@id='input-password']") 
		WebElement input_password;
		
		@FindBy(xpath="//input[@id='input-confirm']")  
		WebElement input_passwordConfirm;
		
		@FindBy(xpath="//div[@class='form-group']//div[@class='col-sm-10']")  
		WebElement radio_btn_yes;
		
		@FindBy(xpath="//input[@name='agree']") 
		WebElement agree_check_box;
		
		@FindBy(xpath="//input[@value='Continue']") 
		WebElement continue_button;
				
		
		@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") 
		WebElement msgTextConfirmation;

//Actions

	public void validateHomePage()
	
	{
		registerAccount.isDisplayed();
	}
		
	public void inputFirstName(String fname)
		
		{
		input_firstName.isDisplayed();
		input_firstName.sendKeys(fname);
		}
		
	public void inputLastName(String lname)
	
	{
		input_lastName.isDisplayed();
		input_lastName.sendKeys(lname);
	}
	
	public void inputEmail(String email)
	
	{
		input_eMail.isDisplayed();
		input_eMail.sendKeys(email);
	}
	
	public void inputNumber(String number)
	
	{
		input_telephone.isDisplayed();
		input_telephone.sendKeys(number);
	}
	
	
	public void InputPassword(String pwd)
	
	{
		input_password.isDisplayed();
		input_password.sendKeys(pwd);
	}
	
	public void InputConfirmPassword(String pwd)
	
	{
		input_passwordConfirm.isDisplayed();
		input_passwordConfirm.sendKeys(pwd);
	}
	
	public void CheckBoxAgree()
	
	{
		agree_check_box.isDisplayed();
		agree_check_box.click();
		
	}
	
	
	public void ContinueButton()
	
	{
		continue_button.isDisplayed();
		continue_button.click();
	}
	
	public String validatecreation() {
		try {
			return (msgTextConfirmation.getText());
		} catch (Exception e)
		{
			return(e.getMessage());	
		}
		
	}


}