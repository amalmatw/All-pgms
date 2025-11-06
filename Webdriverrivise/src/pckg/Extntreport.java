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


public class Extntreport {

	WebDriver d;
	ExtentHtmlReporter Ehr;
	ExtentTest Et;
	ExtentReports Er;
	
	
	@BeforeTest
	public void setup()
	{
		Ehr=new ExtentHtmlReporter("./Reports/R1.html");
		Ehr.config().setDocumentTitle("Auto report");
		Ehr.config().setReportName("Title verification");
		Ehr.config().setTheme(Theme.DARK);
		
		Er=new ExtentReports();
		Er.attachReporter(Ehr);
		Er.setSystemInfo("Tester","Amal");
		Er.setSystemInfo("Browser", "Chrome");
		Er.setSystemInfo("OS", "Windows");
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.google.co.in");
		d.manage().window().maximize();
	}
	
	@Test
	public void begin()
	{
		Et=Er.createTest("Title verification");
		String act=d.getTitle();
		String exp="google";
		
		Assert.assertEquals(act,exp);
	}
	
	@AfterMethod
	public void reportstats(ITestResult r) throws Exception
	{
		if(r.getStatus()==ITestResult.FAILURE)
		{
			Et.log(Status.FAIL,"Test failed"+r.getName());
			Et.log(Status.FAIL,"Reason :"+r.getThrowable());
			
			String path=Extntreport.screenshotz(d,r.getName());
		
			Et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
		}
		else if(r.getStatus()==ITestResult.SKIP)
		{
			Et.log(Status.SKIP,"Test Skipped :"+r.getName());
		}
		else
		{
			Et.log(Status.PASS,"Test Passed: "+r.getName());
		}
	}
	
public static String screenshotz(WebDriver d, String name) throws Exception
	{
		File src= ((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		String destination="./Shots/"+name+".png";
		FileHandler.copy(src, new File(destination));
		return destination;
	}
	
	@AfterTest
	public void end()
	{
		Er.flush();
		d.close();
	}
	
}
