package testCases;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;
import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.ForgotPasswordPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseTestClass;

public class TC_LOG_004 extends BaseTestClass {
	
	
	
	@Test(groups={"Sanity","Master"})
	public  void verify_forgot_password_for_valid_user()
	{

		try 
		{
		softAssert = new SoftAssert();

		logger.info("******** TC_LOG_004_Forgot_Password_Valid_User   ********");
		HomePage hp = new HomePage(driver);
		hp.validateHomePage();
		captureScreen("TC_LOG_004_HomePage");
		
		logger.info("******** Landed to HomePage  ********");
		logger.info("Page title is "+driver.getTitle());
		
		hp.clickMyAccount();
		logger.info("******** Clicked on My Account  ********");
		
		hp.clickLoginLink();
		logger.info("******** Clicked on Login Link  ********");
		
		captureScreen("TC_LOG_004_Login_Screen");
		
		LoginPage lp = new LoginPage(driver);
		
		
		lp.clickForgotPasswordLink();;
		logger.info("******** Clicked on Forgot Password Password Link********");
		
		
	
		
		ForgotPasswordPage fpp = new ForgotPasswordPage(driver);
		
		captureScreen("TC_LOG_004_Forgot_Password_Screen");
		
		softAssert.assertTrue(fpp.isForgotPasswordMessageVisible(),
				"FAIL → System is not navigated to Forgot Password Page");
		
		fpp.enterEmailAddress(p.getProperty("email"));
		logger.info("******** Entered the user email address for resetting the Password ********");
		
		fpp.clickContinueButton();
		logger.info("******** Clicked on Continue Button for resetting the Password ********");
	
		
		
		captureScreen("TC_LOG_004_Forgot_Password_Status_Message_Screen");
	
		softAssert.assertTrue(lp.isForgotPasswordResetWarningVisible(),
				"FAIL → System is not dosplaying the Forgot Password Message");

		String forgotmessagevalue = lp.txtForgotPasswordResetWarningMessage();
		
		softAssert.assertEquals(forgotmessagevalue, "An email with a confirmation link has been sent your email address.",
				"FAIL → System is navigated to Forgot Password Page");
		
		logger.info("Message Displayed: " + forgotmessagevalue);
		
		}
		
		catch (Exception e)
		
		{
			logger.error("######  test case FAILED : TC_LOG_004_Forgot_Password_Valid_User #########" );	
			logger.error("Exception occurred during login test: " + e.getMessage());		
			Assert.fail("Test aborted: " + e.getMessage());
		}
		
		
		finally
		{
			softAssert.assertAll(); // ← reads the collected list and reports
			logger.info("******** Executed the test case: TS_LOG_003_LoginTest_with_non_existing_user  ********");
		}
		
		

		
		
}
	
}
