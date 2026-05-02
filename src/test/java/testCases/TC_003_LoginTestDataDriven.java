package testCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTestClass;

public class TC_003_LoginTestDataDriven extends BaseTestClass {
	

	
	@Test(dataProvider = "LoginData", dataProviderClass = utilities.DataProviders.class,groups={"DataDriven","Master"})
	
	public  void verify_account_logindd(String ddemail, String ddpwd, String exp)
	{
	
		try
		{
		logger.info("******** Starting the test case: TC_003_LoginTestDataDriven  ********");
		HomePage hp = new HomePage(driver);
		hp.validateHomePage();
		logger.info("******** Landed to HomePage  ********");
		logger.info("Page title is "+driver.getTitle());
		hp.clickMyAccount();
		logger.info("******** Clicked on My Account  ********");
		hp.clickLoginLink();;
		logger.info("******** Clicked on Login Link  ********");
		
		LoginPage lp = new LoginPage(driver);
		
		lp.EnterUserName(ddemail);
		logger.info("******** Entered Username  ********");
		
		lp.EnterPassword(ddpwd);
		logger.info("******** Entered Password  ********");
		lp.Click_Loginbutton();
		logger.info("******** Clicked on Login Button  ********");
		
		
		
		MyAccountPage mca = new MyAccountPage(driver);
		
		boolean logincheck = mca.IsMyAccountVisisble();
		
		
	//	Assert.assertTrue(logincheck);
		
		if (exp.equalsIgnoreCase("LogIn to the System")) 
		
		{
			if (logincheck==true) 
			{
			mca.ClickLogout();
			Assert.assertTrue(true);
			}		
			else 
			{
				Assert.assertTrue(false);
			}
		
		}
		
		if (exp.equalsIgnoreCase("Not Login to the System")) 
			
			{
				if (logincheck==true) 
					{
					mca.ClickLogout();
					Assert.assertTrue(false);
					}		
				else 
					{
						Assert.assertTrue(true);
					}
			}
		
		}
		

		catch (Exception e)
			{
				
			}
		
		logger.info("******** Executed the test case: TC_003_LoginTestDataDriven  ********");
	

	}
	
}
