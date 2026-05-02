package utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCheck {
 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	WebDriver driver = new ChromeDriver();
		//Data Format Time stamp in report
		SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
        Date dt = new Date();
        System.out.println(dt);
        String currentdatetimestamp = df.format(dt);
        System.out.println(currentdatetimestamp);
        
        
      //List grops check in report
        List<String> includedGroups = List.of();
        if(!includedGroups.isEmpty())
        {
        	System.out.println(includedGroups.toString());     
        }
        
        else {System.out.println("np");}
        
        
        
    
    

            driver.get("https://tutorialsninja.com/demo");
            driver.manage().window().maximize();
            
            TakesScreenshot takeScreenshot = (TakesScreenshot) driver;
            File sourcefile = takeScreenshot.getScreenshotAs(OutputType.FILE);
            String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\"+ "today" +"_"+currentdatetimestamp;
            File Target = new File(targetFilePath);
            sourcefile.renameTo(Target);
            System.out.println( targetFilePath);

    	
	}

}
