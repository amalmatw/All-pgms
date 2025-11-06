package psg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.slf4j.helpers.Reporter;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Titleverification {
 WebDriver d;
 ExtentHtmlReporter ehr;
 ExtentReports er;
 ExtentTest et;
	
	@BeforeTest
	public void setup()
	{
		ehr=new ExtentHtmlReporter("./Report/R1.html");
		ehr.config().setDocumentTitle("Automation");
		ehr.config().setReportName("Title verification");
		ehr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(ehr);
		er.setSystemInfo("Version", "1.0.0");
		er.setSystemInfo("Tester", "Amal");
		er.setSystemInfo("Browser", "Chrome");
		er.setSystemInfo("OS", "Windows");
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.google.com/");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1()
	{
		et=er.createTest("Title verification");
		String Exp="Gogle";
		String act=d.getTitle();
   //  Assert.assertEquals(act, Exp);
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(Exp, act);
		sa.assertAll();
//		org.testng.Reporter.log("Titleverification");
		d.close();

	}
	@AfterMethod
	public void report(ITestResult I) throws Exception
	{
		if(I.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL, "Failed test "+I.getName());
			et.log(Status.FAIL,"Reason "+I.getThrowable());
			String path=Titleverification.capture(d,I.getName());
		//	et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
			et.addScreenCaptureFromPath(path);
		}
		else if(I.getStatus()==ITestResult.SKIP)
		{
			et.log(Status.SKIP, "Skipped test "+I.getName());
		}
		else if(I.getStatus()==ITestResult.SUCCESS)
		{
			et.log(Status.PASS,"Passed test "+I.getName());
		}
	}
	
	
	
	private static String capture(WebDriver d, String name) throws Exception {
		// TODO Auto-generated method stub
		
		
		File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		String destination="./Screenshot/"+name+".png";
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
