package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.HomePage;
import pageObjects.LogOutPage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTestClass;

public class TC_LOG_005 extends BaseTestClass {
	

	
	@Test (groups={"Master"})
	
	public  void verify_account_logindd()
	{
		softAssert = new SoftAssert();
		try
		{
		logger.info("******** Starting the test case: TC_LOG_005_LogOut   ********");
		HomePage hp = new HomePage(driver);
		hp.validateHomePage();
		
		captureScreen("TC_LOG_005_HomePage");
		
		logger.info("******** Landed to HomePage  ********");
		logger.info("Page title is "+driver.getTitle());
		
		hp.clickMyAccount();
		logger.info("******** Clicked on My Account  ********");
		
		hp.clickLoginLink();;
		logger.info("******** Clicked on Login Link  ********");
		
		LoginPage lp = new LoginPage(driver);
		
		captureScreen("TC_LOG_005_LoginPage");
		
		lp.enterUserName(p.getProperty("email"));
		logger.info("******** Entered Username  ********");
		
		lp.enterPassword(p.getProperty("password"));
		logger.info("******** Entered Password  ********");
		
		captureScreen("TC_LOG_005_LoginPage_Provided_Details");
		
		lp.clickLoginButton();
		logger.info("******** Clicked on Login Button  ********");
		
		
		
		MyAccountPage mca = new MyAccountPage(driver);
		
		boolean logincheck = mca.isMyAccountVisisble();
		
		captureScreen("TC_LOG_005_MyAccountPage");
		
		softAssert.assertTrue(logincheck,
		"FAIL → System is not navigated to My Account Page");
		
		mca.ClickLogout();
		logger.info("******** Clicked on Logout Link  ********");
		
		
		LogOutPage lop = new LogOutPage(driver);
		
		captureScreen("TC_LOG_005_Logout_Page");
		
		lop.clickContinueButton();
		logger.info("******** Clicked on Continue Button for Logout  ********");

		captureScreen("TC_LOG_005_HomePage_After_Logout");
		
		hp.clickMyAccount();
		logger.info("******** Clicked on My Account  ********");
		
		captureScreen("TC_LOG_005_Login_Link__After_Logout");
		
		boolean loginlinkcheck = hp.isLoginLinkVisisble();
		
		softAssert.assertTrue(loginlinkcheck,
				"FAIL → System is not navigated to My Account Page");
		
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
		logger.info("******** Executed the test case: TC_LOG_005_LogOut  ********");
		}
	



	
	}
}
