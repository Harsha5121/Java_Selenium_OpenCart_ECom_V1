package testCases;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTestClass;


	public class TC_LOG_003  extends BaseTestClass {
		
		private static final String NONUSER = "harshabadarada@gmail.com";
		
		
		@Test(groups={"Sanity","Master"})
		public  void verify_login_with_non_existing_user()
		{
			try 
			{
			softAssert = new SoftAssert();

			logger.info("******** TC_LOG_002_LoginTest_with_invalid_password   ********");
			HomePage hp = new HomePage(driver);
			hp.validateHomePage();
			captureScreen("TC_LOG_003_HomePage");
			
			logger.info("******** Landed to HomePage  ********");
			logger.info("Page title is "+driver.getTitle());
			
			hp.clickMyAccount();
			logger.info("******** Clicked on My Account  ********");
			
			hp.clickLoginLink();
			logger.info("******** Clicked on Login Link  ********");
			
			captureScreen("TC_LOG_003_Login_Error_Screen_before");
			
			LoginPage lp = new LoginPage(driver);
			
			lp.enterUserName(NONUSER);
			logger.info("******** Entered Username  ********");
			
			lp.enterPassword(p.getProperty("password"));
			logger.info("******** Entered Password  ********");
			
			captureScreen("TC_LOG_003_Login_Details");
			
			lp.clickLoginButton();
			logger.info("******** Clicked on Login Button  ********");
			
			captureScreen("TC_LOG_003_Login_Error_Screen");
			
		

				
			softAssert.assertTrue(lp.isWarningVisible()
					,"FAIL → Warning message not visible after invalid login");
			
			String loginWarnMsg = lp.invalidLoginErrorWarning();
			
			softAssert.assertEquals(loginWarnMsg, "Warning: No match for E-Mail Address and/or Password.", 
					"Fail → Warning message mismatch. Actual: [" + loginWarnMsg + "]");
			
			logger.info("Actual Error: " + loginWarnMsg);
				
			}

			
		catch (Exception e)
		{
			logger.error("######  test case FAILED : TS_LOG_003_LoginTest_with_non_existing_user #########" );	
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






