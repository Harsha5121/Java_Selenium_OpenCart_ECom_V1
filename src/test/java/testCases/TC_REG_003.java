package testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseTestClass;

public class TC_REG_003 extends BaseTestClass   {
	// TODO Auto-generated constructor stub
	
	

	@Test(dataProvider = "DP_TC_REG_003", dataProviderClass = utilities.DataProviders.class,groups={"DataDriven","Master"})

	
	public  void Submit_registration_with_empty_mandatory_fields(String fname, String lname, String email, String phonenum, String pwd, String cnfpwd)  throws IOException, InterruptedException
	{
		
		try
		
		{
		softAssert = new SoftAssert();
		logger.info("******** Starting the test case: TS_REG_003_Submit registration with empty mandatory fields  ********");
		HomePage hp = new HomePage(driver);
		hp.validateHomePage();
		logger.info("******** Landed to HomePage  ********");
		logger.info("Page title is "+driver.getTitle());
		hp.clickMyAccount();
		logger.info("******** Clicked on My Account  ********");
		captureScreen("HomePage_Landed");

		hp.clickRegLink();
		logger.info("******** Clicked on Registration Link  ********");
		String T002 = captureScreen("RegistrationPage_Landed");
		RegistrationPage regpage = new RegistrationPage(driver);
		regpage.ClearFields();
		regpage.inputFirstName(fname);
		logger.info("******** Entered First Name  ********");
		regpage.inputLastName(lname);
		logger.info("******** Entered Last Name  ********");
		regpage.inputNumber(phonenum);
		logger.info("******** Entered Number  ********");
		regpage.inputEmail(email);
		logger.info("******** Entered Email  ********");
		regpage.InputPassword(pwd);
		logger.info("******** Entered Password  ********");
		regpage.InputConfirmPassword(cnfpwd);
		logger.info("******** Entered Confirm Password  ********");
		regpage.CheckBoxAgree();
		logger.info("******** Selected the Check box  ********");
		captureScreen("Details Entered in Registration Page");
		regpage.ContinueButton();
		logger.info("******** Clicked on Continue Button  ********");
		captureScreen("ErrorDisplay");
		

		if (fname.isEmpty()) {
            String fnameerror = regpage.MandatorErrorforFirstName();
            logger.info("First Name error: " + fnameerror);
            softAssert.assertEquals(fnameerror,
                    "First Name must be between 1 and 32 characters!",
                    "First Name validation failed");
            if (!fnameerror.equals("First Name must be between 1 and 32 characters!"))  //only for Error Logs for failure
                logger.error("First Name validation FAILED. Actual: " + fnameerror);	//only for Error Logs for failure


        if (lname.isEmpty()) {
            String lnameerror = regpage.MandatorErrorforLastName();
            logger.info("Last Name error: " + lnameerror);
            softAssert.assertEquals(lnameerror,
                    "Last Name must be between 1 and 32 characters!",
                    "Last Name validation failed");
            if (!lnameerror.equals("Last Name must be between 1 and 32 characters!"))  //only for Error Logs for failure
                logger.error("Last Name validation FAILED. Actual: " + lnameerror);    //only for Error Logs for failure
        }

        if (phonenum.isEmpty()) {
            String numbererror = regpage.MandatorErrorforNumber();
            logger.info("Phone error: " + numbererror);
            softAssert.assertEquals(numbererror,
                    "Telephone must be between 3 and 32 characters!",
                    "Phone validation failed");
            if (!numbererror.equals("Telephone must be between 3 and 32 characters!"))		//only for Error Logs for failure
                logger.error("Phone validation FAILED. Actual: " + numbererror);			//only for Error Logs for failure
        }




        if (pwd.isEmpty()) {
            String pwderror    = regpage.MandatorErrorforPassword();
            String cnfpwderror = regpage.NotMatchConfirmPassword();
            logger.info("Password error: " + pwderror);
            logger.info("Confirm Password error: " + cnfpwderror);
            softAssert.assertEquals(pwderror,
                    "Password must be between 4 and 20 characters!",
                    "Password validation failed");
            softAssert.assertEquals(cnfpwderror,
                    "Password confirmation does not match password!",
                    "Confirm Password validation failed");
            if (!pwderror.equals("Password must be between 4 and 20 characters!"))     		//only for Error Logs for failure
                logger.error("Password validation FAILED. Actual: " + pwderror);			//only for Error Logs for failure
            if (!cnfpwderror.equals("Password confirmation does not match password!"))		//only for Error Logs for failure
                logger.error("Confirm Password validation FAILED. Actual: " + cnfpwderror);	//only for Error Logs for failure
        }
	
	}
	
	

        if (cnfpwd.isEmpty() && !pwd.isEmpty()) {
            String cnfpwderror = regpage.NotMatchConfirmPassword();
            logger.info("Confirm Password error: " + cnfpwderror);
            softAssert.assertEquals(cnfpwderror,
                    "Password confirmation does not match password!",
                    "Confirm Password validation failed");
            if (!cnfpwderror.equals("Password confirmation does not match password!"))
                logger.error("Confirm Password validation FAILED. Actual: " + cnfpwderror);
		}

		logger.info("******** Executed the test case: TS_REG_003_Submit_registration_with_empty_mandatory_fields  ********");
		
	
		
		}
		
		catch (Exception e)
		{
			logger.error("Exception occurred during login test: " + e.getMessage());
	        Assert.fail("Test failed due to exception: " + e.getMessage());
		}
		
		finally {
		    softAssert.assertAll(); // ← reads the collected list and reports
		}
		
		logger.info("******** Executed the test case: TC_REG_003_invalid_email_format_during_registration  ********");
	}
}