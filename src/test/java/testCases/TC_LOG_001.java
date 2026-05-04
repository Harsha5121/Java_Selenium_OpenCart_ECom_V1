package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTestClass;

public class TC_LOG_001 extends BaseTestClass {

	
	@Test(groups={"Sanity","Master"})
	
	public  void verify_account_login()
	{
	
		try
		{
		softAssert = new SoftAssert();
		logger.info("******** Starting the test case: TC_LOG_001_LoginTest  ********");
		HomePage hp = new HomePage(driver);
		hp.validateHomePage();
		captureScreen("TC_LOG_001_Home_Page");
		logger.info("******** Landed to HomePage  ********");
		logger.info("Page title is "+driver.getTitle());
		hp.clickMyAccount();
		logger.info("******** Clicked on My Account  ********");
		hp.clickLoginLink();
		logger.info("******** Clicked on Login Link  ********");
		
		captureScreen("TC_LOG_001_Login_Page");
		
		
		LoginPage lp = new LoginPage(driver);
		
		lp.enterUserName(p.getProperty("email"));
		logger.info("******** Entered Username  ********");
		
		lp.enterPassword(p.getProperty("password"));
		logger.info("******** Entered Password  ********");
		lp.clickLoginButton();
		logger.info("******** Clicked on Login Button  ********");
		
		captureScreen("TC_LOG_001_LoginPage_Submitted_Details");
		
		MyAccountPage mca = new MyAccountPage(driver);
		
		boolean logincheck = mca.isMyAccountVisisble();
		String LoginMsg = mca.loginMessage();
		
		softAssert.assertEquals(LoginMsg, "My Account", "Fail - User not Logged into the system ");
		
		}
		
		catch (Exception e)
		{
			logger.info("####### test case failed: TC_LOG_001_LoginTest  #######");
			logger.error("Exception occurred during login test: " + e.getMessage());
			Assert.fail("Test failed due to exception: " + e.getMessage());	
			
		}
		
		finally
		
		{
		softAssert.assertAll(); // ← reads the collected list and reports
		logger.info("******** Executed the test case: TC_LOG_001_LoginTest  ********");
		}
		
		
	}
	
	

}



