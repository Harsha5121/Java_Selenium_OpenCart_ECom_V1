package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseTestClass;

public class TC_REG_005 extends BaseTestClass   {
	// TODO Auto-generated constructor stub
	
	private static final String NOTMATCHINGPWD = "abcdef";
	
	@Test(groups={"Regression","Master"})
	
	public  void verify_password_mismatch_during_registration()  throws IOException
		{
	
		try
		{
			softAssert = new SoftAssert();
			logger.info("******** Starting the test case: TS_REG_005_Password_mismatch_during_registration ********");
			
			
			HomePage hp = new HomePage(driver);
			hp.validateHomePage();
			logger.info("******** Landed to HomePage  ********");
			logger.info("Page title is "+driver.getTitle());
			hp.clickMyAccount();
			logger.info("******** Clicked on My Account  ********");
			
			
			captureScreen("TC_REG_005_HomePage_Landed");
			
			hp.clickRegLink();
			logger.info("******** Clicked on Registration Link  ********");
			
			captureScreen("TC_REG_005_RegistrationPage_Landed");
			
			
			RegistrationPage regpage = new RegistrationPage(driver);
			regpage.validateRegisterPage(); 
			regpage.ClearFields();
			
			regpage.inputFirstName(randomStringFname());
			logger.info("******** Entered First Name  ********");
			
			regpage.inputLastName(randomStringLname());
			logger.info("******** Entered Last Name  ********");
			
			regpage.inputNumber(randommobilenumber());
			logger.info("******** Entered Number  ********");
			
			regpage.inputEmail(randomStringemail()+"@gmail.com");
			logger.info("******** Entered Email  ********");
			
			regpage.InputPassword(p.getProperty("password"));
			logger.info("******** Entered Password  ********");
			
			regpage.InputConfirmPassword(NOTMATCHINGPWD);
			logger.info("******** Entered Confirm Password  ********");
			
			regpage.CheckBoxAgree();
			logger.info("******** Selected the Check box  ********");
			
			captureScreen("TC_REG_005_Details_Entered_Registration_Page");
			
			regpage.ContinueButton();
			logger.info("******** Clicked on Continue Button  ********");
			
			captureScreen("TC_REG_005_Confirm_Password_error");
			
			String cnfpwderror = regpage.NotMatchConfirmPassword();
            logger.info("Confirm Password error: " + cnfpwderror);
            
            softAssert.assertEquals(cnfpwderror,
                    "Password confirmation does not match password!",
                    "Confirm Password validation failed");
           
            if (!cnfpwderror.equals("Password confirmation does not match password!"))   	//only for Error Logs for failure
                logger.error("Confirm Password validation FAILED. Actual: " + cnfpwderror); //only for Error Logs for failure

		}
		
		catch (Exception e)
		{
			logger.error("######  test case FAILED : TS_REG_005_Password_mismatch_during_registration #########" );	
			logger.error("Exception occurred during login test: " + e.getMessage());
			Assert.fail("Test failed due to exception: " + e.getMessage());	
		}
			
			
		finally {
		    softAssert.assertAll(); // ← reads the collected list and reports
		    logger.info("******** Executed the test case: TS_REG_005_Password_mismatch_during_registration  ********");
		}	
			
			
	}
	
	

	
}


