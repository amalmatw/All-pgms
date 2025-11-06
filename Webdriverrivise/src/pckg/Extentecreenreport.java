package pckg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Extentecreenreport {

	WebDriver d;
	ExtentHtmlReporter ehr;
	ExtentTest et;
	ExtentReports er;
	
	@BeforeTest
	public void setup()
	{
		ehr=new ExtentHtmlReporter("./Reports/R2.html");
		ehr.config().setDocumentTitle("Automation Report");
		ehr.config().setReportName("Verification Test");
		ehr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(ehr);
		er.setSystemInfo("Version", "1.02");
		er.setSystemInfo("OS", "Windows");
		er.setSystemInfo("Browser", "Chrome");
		er.setSystemInfo("Tester", "Amal");
		
		
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.facebook.com");
		d.manage().window().maximize();
	}
	
	@Test
	public void begin()
	{
		et=er.createTest("Title verification");
		String Act=d.getTitle();
		String Exp="facebook";
		
		Assert.assertEquals(Act, Exp);
	}
	
	@AfterMethod
	public void last(ITestResult I) throws Exception
	{
		if(I.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL, "Failed test "+I.getName());
			et.log(Status.FAIL,"Reason for failure "+I.getThrowable());
			
			String path=Extentecreenreport.Scrn(d,I.getName());
			
			et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
		}
		else if(I.getStatus()==ITestResult.SKIP)
		{
			et.log(Status.SKIP, "Skipped test"+I.getName());
		}
		else
		{
			et.log(Status.PASS, "Passed test"+I.getName());
		}
	}
	public static String Scrn(WebDriver d,String name) throws Exception
	{
		File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		String destination="./Shots/"+name+".png";
		FileHandler.copy(src, new File(destination));
		return destination;
		
	}
	@AfterTest
	public void end()
	{
		er.flush();
		d.close();
	}
}

