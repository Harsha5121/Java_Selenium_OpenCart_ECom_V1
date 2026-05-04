package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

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
		
		//tc002
		
		@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']") 
		WebElement DuplicationError;
		
		
		
		//tc003



		@FindBy(xpath="//div[contains(@class,'text-danger') and contains(text(),'First Name must be between 1 and 32 characters!')]") WebElement MandatorErrorforFirstName;
		@FindBy(xpath="//div[contains(@class,'text-danger') and contains(text(),'Last Name must be between 1 and 32 characters!')]") WebElement MandatorErrorforLastName;
		@FindBy(xpath="//div[contains(@class,'text-danger') and contains(text(),'Telephone must be between 3 and 32 characters!')]") WebElement MandatorErrorforNumber;
		@FindBy(xpath="//div[contains(@class,'text-danger') and contains(text(),'E-Mail Address does not appear to be valid!')]")    WebElement MandatorErrorforEmail;
		@FindBy(xpath="//div[contains(@class,'text-danger') and contains(text(),'Password must be between 4 and 20 characters!')]") WebElement MandatorErrorforPassword;
		//only pwd is given
		@FindBy(xpath="//div[contains(@class,'text-danger') and contains(text(),'Password confirmation does not match password!')]")  WebElement NotMatchConfirmPassword;
		





//Actions

		
	private WebDriverWait getWait() 
	{
	    return new WebDriverWait(driver, Duration.ofSeconds(10));
	}
		
	public void validateRegisterPage()
	
	{
		registerAccount.isDisplayed();
	}
		
	public void inputFirstName(String fname)
		
		{
	    getWait().until(ExpectedConditions.visibilityOf(input_firstName));
		input_firstName.sendKeys(fname);
		}
		
	public void inputLastName(String lname)
	
	{
		getWait().until(ExpectedConditions.visibilityOf(input_lastName));
		input_lastName.sendKeys(lname);
	}
	
	public void inputEmail(String email)
	
	{
		getWait().until(ExpectedConditions.visibilityOf(input_eMail));
		input_eMail.sendKeys(email);
	}
	
	public void inputNumber(String number)
	
	{
		getWait().until(ExpectedConditions.visibilityOf(input_telephone));
		input_telephone.sendKeys(number);
	}
	
	
	public void InputPassword(String pwd)
	
	{
		getWait().until(ExpectedConditions.visibilityOf(input_password));
		input_password.sendKeys(pwd);
	}
	
	public void InputConfirmPassword(String pwd)
	
	{
		getWait().until(ExpectedConditions.visibilityOf(input_passwordConfirm));
		input_passwordConfirm.sendKeys(pwd);
	}
	
	public void ClearFields()
		
		{
			input_firstName.clear();
			input_lastName.clear();
			input_eMail.clear();
			input_telephone.clear();
			input_password.clear();
			input_passwordConfirm.clear();
		}
	
	
	
	public void CheckBoxAgree()
	
	{
		getWait().until(ExpectedConditions.elementToBeClickable(agree_check_box));
		agree_check_box.click();
		
	}
	
	
	public void ContinueButton()
	
	{
		getWait().until(ExpectedConditions.elementToBeClickable(continue_button));
		continue_button.click();
	}
	
	public String validatecreation() {
		getWait().until(ExpectedConditions.visibilityOf(msgTextConfirmation));
		try {
			return (msgTextConfirmation.getText());
		} catch (Exception e)
		{
			return(e.getMessage());	
		}
	}
	
	
	
		public String DuplicationErrorMsg() {
			getWait().until(ExpectedConditions.visibilityOf(DuplicationError));
			try {
				return (DuplicationError.getText());
			} 
			catch (Exception e)
			{
				return(e.getMessage());	
			}
		}
		
		
		public boolean isDuplicationErrorMsg() {
			getWait().until(ExpectedConditions.visibilityOf(DuplicationError));
				return (DuplicationError.isDisplayed());
		}
		
		//tc003
		
		public String MandatorErrorforFirstName() {
			getWait().until(ExpectedConditions.visibilityOf(MandatorErrorforFirstName));
			try {
				
				return (MandatorErrorforFirstName.getText());
			} 
			catch (Exception e)
			{
				return(e.getMessage());	
			}
		}
		
		
		public String MandatorErrorforLastName() {
			getWait().until(ExpectedConditions.visibilityOf(MandatorErrorforLastName));
			try {
				
				return (MandatorErrorforLastName.getText());
			} 
			catch (Exception e)
			{
				return(e.getMessage());	
			}
		}
		
		public String MandatorErrorforNumber() {
			getWait().until(ExpectedConditions.visibilityOf(MandatorErrorforNumber));
			try {
				
				return (MandatorErrorforNumber.getText());
			} 
			catch (Exception e)
			{
				return(e.getMessage());	
			}
		}
		
		
		public String MandatorErrorforEmail() {
			getWait().until(ExpectedConditions.visibilityOf(MandatorErrorforEmail));
			try {
				return (MandatorErrorforEmail.getText());
			} 
			catch (Exception e)
			{
				return(e.getMessage());	
			}
		}
		
		
		
		public String MandatorErrorforPassword() {
			getWait().until(ExpectedConditions.visibilityOf(MandatorErrorforPassword));
			try {
				return (MandatorErrorforPassword.getText());
			} 
			catch (Exception e)
			{
				return(e.getMessage());	
			}
		}
		
		
		public String NotMatchConfirmPassword() {
			getWait().until(ExpectedConditions.visibilityOf(NotMatchConfirmPassword));
			try {
				return (NotMatchConfirmPassword.getText());
			} 
			catch (Exception e)
			{
				return(e.getMessage());	
			}
			
			
			
			
			
			
		}
		
		
		
}

