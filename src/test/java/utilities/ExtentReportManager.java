package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.EmailAttachment;
import org.apache.commons.mail.ImageHtmlEmail;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import testBase.BaseTestClass;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    String repName;

    // On Start Execution
    public void onStart(ITestContext testContext) {

        // Timestamp
        SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
        Date dt = new Date();
        String currentdatetimestamp = df.format(dt);

        // Report Name
        repName = "Test-Report-" + currentdatetimestamp + ".html";

        // Report Path
        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);

        // Configuration
        sparkReporter.config().setDocumentTitle("OpenCart Automation Report");
        sparkReporter.config().setReportName("OpenCart Functional Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        // Attach
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        // System Info
        extent.setSystemInfo("Application", "OpenCart");
        extent.setSystemInfo("Module", "Functional Testing");
        extent.setSystemInfo("Sub Module", "Regression");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("HostOS", System.getProperty("os.name"));
        String RemoteOS = testContext.getCurrentXmlTest().getParameter("os");
        extent.setSystemInfo("OS",RemoteOS);
        String browser = testContext.getCurrentXmlTest().getParameter("browser");
        extent.setSystemInfo("Browser", browser);
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
        
        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
        if(!includedGroups.isEmpty())
        {
        	extent.setSystemInfo("Groups",includedGroups.toString());
        }
    }

    // Test Start
    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getTestClass().getName());
        test.log(Status.INFO, "Test Started: " + result.getName());
        test.assignCategory(result.getMethod().getGroups());
    }

    // Test Success
    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS, "Test Passed: " + result.getName());
    }

    // Test Failure
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, "Test Failed: " + result.getName());
        test.log(Status.FAIL, "Failure Cause: " + result.getThrowable().getMessage());

        try {
            String imgPath = new BaseTestClass().captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Test Skipped
    public void onTestSkipped(ITestResult result) {

        test.log(Status.SKIP, "Test Skipped: " + result.getName());
    }

    // Finish
    public void onFinish(ITestContext testContext) {

        extent.flush();
        
        String ExtentReportView = ".\\reports\\" + repName;
        File extentReport = new File(ExtentReportView);
        
        try {
        	Desktop.getDesktop().browse(extentReport.toURI());
        	}
        catch (IOException e)
        {
        	e.printStackTrace();
        }
        
        /*  

        try {
            // Report path
            String reportPath = System.getProperty("user.dir") + "\\reports\\" + repName;

            // Email object
            ImageHtmlEmail email = new ImageHtmlEmail();

            // SMTP Configuration
            email.setHostName("smtp.gmail.com");
            email.setSmtpPort(465);
            email.setAuthenticator(new DefaultAuthenticator("sriharshasaikamesh@gmail.com", "Kamesh@123"));
            email.setStartTLSEnabled(true);

            // Sender & Receiver
            email.setFrom("sriharshasaikamesh@gmail.com");
            email.addTo("sriharshasaikamesh@gmail.com");

            // Subject
            SimpleDateFormat df = new SimpleDateFormat("yyyy.MMM.dd");
            Date dt = new Date();
            String currentdatetimestamp = df.format(dt);
            email.setSubject("Automation Execution Report"+currentdatetimestamp);

            // Email Message
            email.setHtmlMsg(
                    "<h2>Automation Execution Completed</h2>" +
                    "<p>Please find attached Extent Report.</p>"
            );

            // Attach Extent Report
            EmailAttachment attachment = new EmailAttachment();
            attachment.setPath(reportPath);
            attachment.setDisposition(EmailAttachment.ATTACHMENT);
            attachment.setDescription("Extent Report");
            attachment.setName(repName);

            email.attach(attachment);

            // Send Email
            email.send();

            System.out.println("Extent Report emailed successfully.");

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    */
   
        
    }  
    
    
}