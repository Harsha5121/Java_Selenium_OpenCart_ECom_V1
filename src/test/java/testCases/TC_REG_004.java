package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseTestClass;

public class TC_REG_004 extends BaseTestClass   {
	// TODO Auto-generated constructor stub
	
	private static final String INVALID_EMAIL = "invalidemail";
	
	
	@Test(groups={"Regression","Master"})
	
		public  void invalid_email_format_during_registration()  throws IOException
		{
		
		try {
			softAssert = new SoftAssert();
			logger.info("******** Starting the test case: TC_REG_004_invalid_email_format_during_registration  ********");
			HomePage hp = new HomePage(driver);
			
			
			
			hp.validateHomePage();
			logger.info("******** Landed to HomePage  ********");
			logger.info("Page title is "+driver.getTitle());
			hp.clickMyAccount();
			logger.info("******** Clicked on My Account Link  ********");
			captureScreen("TC_REG_004_HomePage_Landed");			
			hp.clickRegLink();
			logger.info("******** Clicked on Registration Link  ********");
			captureScreen("TC_REG_004_RegistrationPage_Landed");
			
			  // ---- Enter test data (invalid email) ----
			
			RegistrationPage regpage = new RegistrationPage(driver);
			regpage.validateRegisterPage(); 
			regpage.ClearFields();
			
			regpage.inputFirstName(randomStringFname());
			logger.info("******** Entered First Name ********");
			regpage.inputLastName(randomStringLname());
			logger.info("******** Entered Last Name  ********");
			regpage.inputNumber(randommobilenumber());
			logger.info("******** Entered Number  ********");
			regpage.inputEmail(INVALID_EMAIL);
			logger.info("******** Entered Email  ********");
			regpage.InputPassword("harsha");
			logger.info("******** Entered Password  ********");
			regpage.InputConfirmPassword("harsha");
			logger.info("******** Entered Confirm Password  ********");
			regpage.CheckBoxAgree();
			logger.info("******** Selected the Check box  ********");
			captureScreen("TC_REG_004_Details Entered in Registration Page");
			regpage.ContinueButton();
			logger.info("******** Clicked on Continue Button  ********");
			
			String emailerror = regpage.MandatorErrorforEmail();
			softAssert.assertEquals(emailerror, "E-Mail Address does not appear to be valid!",
					"Email validation failed - System is not throwing the UI warning");
			
			
		}
		
		catch (Exception e)
		
		{
			logger.error("test case FAILED : TC_REG_004_invalid_email_format_during_registration");
			logger.error("Exception occurred during login test: " + e.getMessage());
			Assert.fail("Test failed due to exception: " + e.getMessage());			
		}
		
	
		finally {
		    softAssert.assertAll(); // ← reads the collected list and reports
		    logger.info("******** Executed the test case: TC_REG_004_invalid_email_format_during_registration  ********");
		}
			
			
		}
	
}


