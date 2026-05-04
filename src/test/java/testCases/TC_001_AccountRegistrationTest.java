package testCases;
import static org.testng.Assert.fail;

import java.io.IOException;
import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import org.apache.commons.text.RandomStringGenerator;
import pageObjects.BasePage;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseTestClass;




public class TC_001_AccountRegistrationTest extends BaseTestClass  {


	@Test(groups={"Regression","Master"})
	public  void verify_account_registration()  throws IOException
	{
		
		logger.info("******** Starting the test case: TC_001_AccountRegistrationTest extends BaseTestClass  ********");
		HomePage hp = new HomePage(driver);
		hp.validateHomePage();
		logger.info("******** Landed to HomePage  ********");
		logger.info("Page title is "+driver.getTitle());
		hp.clickMyAccount();
		logger.info("******** Clicked on My Account  ********");
		
		
		String T001 = captureScreen("HomePage_Landed");
		
		hp.clickRegLink();
		logger.info("******** Clicked on Registration Link  ********");
		String T002 = captureScreen("RegistrationPage_Landed");
		try
		{	
		
		RegistrationPage regpage = new RegistrationPage(driver);
		regpage.inputFirstName(randomStringFname());
		logger.info("******** Entered First Name  ********");
		regpage.inputLastName(randomStringLname());
		logger.info("******** Entered Last Name  ********");
		regpage.inputNumber(randommobilenumber());
		logger.info("******** Entered Number  ********");
		regpage.inputEmail(randomStringemail()+"@gmail.com");
		logger.info("******** Entered Email  ********");
		regpage.InputPassword("harsha");
		logger.info("******** Entered Password  ********");
		regpage.InputConfirmPassword("harsha");
		logger.info("******** Entered Confirm Password  ********");
		regpage.CheckBoxAgree();
		logger.info("******** Selected the Check box  ********");
		
		String T003 = captureScreen("Details Entered in Registration Page");
		regpage.ContinueButton();
		logger.info("******** Clicked on Continue Button  ********");
		
		String T004 = captureScreen("Account Creation Result");
		String cnfm = regpage.validatecreation();
		if (cnfm.equals("Your Account Has Been Created!"))
		{
			
			Assert.assertTrue(true);
		}
		else
		{
			logger.debug("Debug Logs!!!");
			logger.error("Error Logs");
		}
		
		
		}
		
		catch (Exception e)
		{
			Assert.fail();
		}
		
		logger.info("******** Executed the test case: TC_001_AccountRegistrationTest extends BaseTestClass  ********");
		
	}
	
	

	}