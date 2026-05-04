package testCases;

import static org.testng.Assert.fail;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseTestClass;

public class TC_REG_002 extends BaseTestClass {

    /**
     * Test Case  : TC_REG_002
     * Objective  : Verify registration behavior for both existing email IDs.
     * Scenario : Existing email → Error warning displayed, user stays on Registration page.
     * 
     *
     * emailType - Pass "existing" or "new" via Properties File
     */
    @Test(groups = {"Regression", "Master"})
    public void verify_account_registration_with_existing_useremail()
            throws IOException {

        logger.info("======== START: TC_REG_002_verify_account_registration ========");

        // ── Step 1: Navigate to Home Page ──────────────────────────────────────
        HomePage hp = new HomePage(driver);
        hp.validateHomePage();
        logger.info("Landed on Home Page | Title: " + driver.getTitle());

        // ── Step 2: Navigate to Registration Page ──────────────────────────────
        hp.clickMyAccount();
        captureScreen("01_HomePage_MyAccount_Clicked");

        hp.clickRegLink();
        captureScreen("02_RegistrationPage_Loaded");
        logger.info("Navigated to Registration Page");

        // ── Step 3: Determine email based on parameter ─────────────────────────
        String emailToUse;
        if (p.getProperty("emailType").equalsIgnoreCase("existing")) 
        {
            emailToUse = p.getProperty("email");           // pre-registered email from config
            logger.info("Using EXISTING email: " + emailToUse);
        } else {
            emailToUse = randomStringemail()+"@gmail.com";            // brand-new unique email
            logger.info("Using NEW email: " + emailToUse);
        }

        // ── Step 4: Fill Registration Form ─────────────────────────────────────
        RegistrationPage regPage = new RegistrationPage(driver);

        regPage.inputFirstName(randomStringFname());
        logger.info("First Name entered");

        regPage.inputLastName(randomStringLname());
        logger.info("Last Name entered");

        regPage.inputNumber(randommobilenumber());
        logger.info("Phone Number entered");

        regPage.inputEmail(emailToUse);
        logger.info("Email entered: " + emailToUse);

        regPage.InputPassword("Harsha@123");            // use strong password in real suite
        logger.info("Password entered");

        regPage.InputConfirmPassword("Harsha@123");
        logger.info("Confirm Password entered");

        regPage.CheckBoxAgree();
        logger.info("Privacy Policy checkbox selected");

        captureScreen("03_RegistrationForm_Filled");

        // ── Step 5: Submit the form ─────────────────────────────────────────────
        
        regPage.ContinueButton();
        logger.info("Continue button clicked");
        captureScreen("04_AfterContinue_Clicked");

        // ── Step 6: Assert based on email type ─────────────────────────────────
        
        if (p.getProperty("emailType").equalsIgnoreCase("existing")) 
        {
            assertExistingEmailBehavior(regPage);
            
        } 
        
        else 
        {
            assertNewEmailBehavior(regPage);
        }

        logger.info("======== END: TC_REG_002_verify_account_registration ========");
    }
    
    
    
    
    
    

    // ── Assertion: Existing Email → Error must appear ───────────────────────────
    
    private void assertExistingEmailBehavior(RegistrationPage regPage) throws IOException {

        logger.info("Validating: Error message should be displayed for existing email");

        String actualError = regPage.DuplicationErrorMsg();   // your existing POM method
        String expectedError = "Warning: E-Mail Address is already registered!";

        logger.info("Error message captured: [" + actualError + "]");
        captureScreen("05_ExistingEmail_ErrorDisplayed");

        Assert.assertEquals(actualError, expectedError,
            "FAIL → Expected duplicate email error was not shown. " + "Actual message: [" + actualError + "]");


        logger.info("PASS → Duplicate email error displayed correctly. User remains on Registration page.");
    }

    
    // ── Assertion: New Email → No error, registration succeeds ─────────────────
    
    private void assertNewEmailBehavior(RegistrationPage regPage) throws IOException {

        logger.info("Validating: No error should appear for new email — successful registration expected");
        Assert.fail();

     /*   boolean isErrorVisible = regPage.isDuplicationErrorMsg();  // add this method in POM (see below)
        captureScreen("05_NewEmail_RegistrationResult");

        Assert.assertTrue(isErrorVisible, "FAIL → Duplicate email error was unexpectedly shown for a NEW email address.");

	logger.info("PASS → No error displayed. New email registered successfully.");

    */
    
        
    }

    }
