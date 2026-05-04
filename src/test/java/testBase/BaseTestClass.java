package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import pageObjects.BasePage;
import pageObjects.BasePage;
import pageObjects.HomePage;
import org.testng.asserts.SoftAssert;

public class BaseTestClass  {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	public SoftAssert softAssert;

	@BeforeClass(groups = {"Sanity","Regression","Master"})
	@Parameters({"os", "browser", "url"})
	public void setup(String os, String br, String url) throws IOException {

	    // ==========================
	    // LOAD CONFIG
	    // ==========================
	    FileInputStream file = new FileInputStream(".//src//test//resources//config.properties");

	    logger = LogManager.getLogger(this.getClass());

	    p = new Properties();
	    p.load(file);
	    
	   
	    // Priority:


	
	    
	   String executionEnv = System.getProperty("execution_env",p.getProperty("execution_env"));

	    // ==========================
	    // REMOTE EXECUTION
	    // ==========================
	    if (p.getProperty("execution_env").equalsIgnoreCase("Remote")) {

	        logger.info("Running tests on SELENIUM GRID");

	        if (br.equalsIgnoreCase("chrome")) {

	            ChromeOptions options = new ChromeOptions();

	            // Docker/Grid Stability Flags
	            options.addArguments("--no-sandbox");
	            options.addArguments("--disable-dev-shm-usage");
	            options.addArguments("--disable-gpu");
	            options.addArguments("--remote-allow-origins=*");
	            options.setPlatformName(os);
	            logger.info(os);
	            driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);
	        }

	        else if (br.equalsIgnoreCase("edge")) {

	            EdgeOptions options = new EdgeOptions();
	            options.addArguments("--no-sandbox");
	            options.addArguments("--disable-dev-shm-usage");
	            options.addArguments("--disable-gpu");
	            options.addArguments("--remote-allow-origins=*");
	            options.setPlatformName(os);
	            logger.info(os);
	            driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);
	        }

	        else if (br.equalsIgnoreCase("firefox")) {

	            FirefoxOptions options = new FirefoxOptions();
	            options.addArguments("--no-sandbox");
	            options.addArguments("--disable-dev-shm-usage");
	            options.addArguments("--disable-gpu");

	            options.setPlatformName(os);
	            driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);
	        }

	        else {
	            throw new IllegalArgumentException("Invalid browser for remote execution: " + br);
	        }
	    }

	    // ==========================
	    // LOCAL EXECUTION
	    // ==========================
	    else if (p.getProperty("execution_env").equalsIgnoreCase("Local")) {

	        logger.info("Running tests on Local Machine");

	        switch (br.toLowerCase()) {

	            case "chrome":

	                ChromeOptions chromeOptions = new ChromeOptions();
	                chromeOptions.addArguments("--remote-allow-origins=*");

	                driver = new ChromeDriver(chromeOptions);
	                break;

	            case "edge":
	                driver = new EdgeDriver();
	                break;

	            case "firefox":
	                driver = new FirefoxDriver();
	                break;

	            default:
	                throw new IllegalArgumentException("Invalid browser for local execution: " + br);
	        }
	    }

	    // ==========================
	    // INVALID EXECUTION TYPE
	    // ==========================
	    else {
	        throw new IllegalArgumentException("execution_env must be Local or Remote");
	    }

	    // ==========================
	    // COMMON DRIVER CONFIG
	    // ==========================
	    driver.manage().deleteAllCookies();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	    driver.manage().window().maximize();
	    driver.get(url);

	    logger.info("Execution Environment: " + executionEnv);
	    logger.info("OS: " + os);
	    logger.info("Browser: " + br);
	    logger.info("URL: " + url);
	    logger.info("Application launched successfully");
	}	
	

	@AfterClass (groups={"Sanity","Regression","Master"})
	public void tearDown()
	{
	driver.quit();	
	}

	
	public String captureScreen(String tname)
	{		SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
        Date dt = new Date();
        String currentdatetimestamp = df.format(dt);
        
        
        TakesScreenshot takeScreenshot = (TakesScreenshot)driver;
        File sourcefile = takeScreenshot.getScreenshotAs(OutputType.FILE);
        String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\"+ tname +"_"+currentdatetimestamp+".png";
        File Target = new File(targetFilePath);
        sourcefile.renameTo(Target);
        return targetFilePath;
	}
	

	 public String randomStringemail() {
	        String GeneratedEmail = RandomStringUtils.randomAlphabetic(9);
	        return GeneratedEmail.toLowerCase();
	    }
	        
	        public String randomStringFname() {
	        String GeneratedFname = RandomStringUtils.randomAlphabetic(6);
	        return GeneratedFname.toLowerCase();
	        }
	        
	        public String randomStringLname() {
	          String GeneratedLname = RandomStringUtils.randomAlphabetic(6);
	          return GeneratedLname.toLowerCase();
	        }		  
	         
	        
	        public String randommobilenumber() {
		      String GeneratedNumber = RandomStringUtils.randomNumeric(10);
		      return GeneratedNumber;
	          }

            
}

