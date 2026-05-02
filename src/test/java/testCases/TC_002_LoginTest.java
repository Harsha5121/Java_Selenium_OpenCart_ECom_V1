package testCases;

import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.reactivex.rxjava3.exceptions.Exceptions;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTestClass;

public class TC_002_LoginTest extends BaseTestClass {
	
	@Test(groups={"Sanity","Master"})
	
	public  void verify_account_login()
	{
	
		//try
		//{
		
		logger.info("******** Starting the test case: TC_002_LoginTest  ********");
		HomePage hp = new HomePage(driver);
		hp.validateHomePage();
		logger.info("******** Landed to HomePage  ********");
		logger.info("Page title is "+driver.getTitle());
		hp.clickMyAccount();
		logger.info("******** Clicked on My Account  ********");
		hp.clickLoginLink();;
		logger.info("******** Clicked on Login Link  ********");
		
		LoginPage lp = new LoginPage(driver);
		
		lp.EnterUserName(p.getProperty("email"));
		logger.info("******** Entered Username  ********");
		
		lp.EnterPassword(p.getProperty("password"));
		logger.info("******** Entered Password  ********");
		lp.Click_Loginbutton();
		logger.info("******** Clicked on Login Button  ********");
		
		MyAccountPage mca = new MyAccountPage(driver);
		
		boolean logincheck = mca.IsMyAccountVisisble();
		Assert.assertTrue(logincheck);
	//	}
		
	/*	catch (Exception e)
		{
			
		}
		
	*/	
		
		logger.info("******** Executed the test case: TC_002_LoginTest  ********");
	}
	
	

}
