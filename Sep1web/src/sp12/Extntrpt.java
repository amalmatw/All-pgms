package sp12;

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

public class Extntrpt {
	
	WebDriver d;
	ExtentHtmlReporter ehr;
	ExtentReports er;
	ExtentTest et;
	
	@BeforeTest
	public void setup()
	{
		ehr=new ExtentHtmlReporter("./Report/r1.html");
		ehr.config().setDocumentTitle("Automation test");
		ehr.config().setReportName("Functional test");
		ehr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(ehr);
		er.setSystemInfo("Version", "1.0.0");
		er.setSystemInfo("Tester", "Amal");
		er.setSystemInfo("Reported to ","Aswina");
		er.setSystemInfo("OS", "Windows11");
		er.setSystemInfo("Browser", "Chrome");
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.google.com");
		d.manage().window().maximize();
	}
	
	@Test
	public void title()
	{
		et=er.createTest("Title verification");
		String exp="google";
		String act=d.getTitle();
		
		Assert.assertEquals(act, exp);
	}
	
	@Test
	public void element()
	{
		et=er.createTest("Element contains");
		String exp="I'm Feeling Lucky";
		String act=d.getPageSource();
		
		Assert.assertTrue(act.contains(exp));
	}
	
	@AfterMethod
	public void report(ITestResult I) throws Exception
	{
		if(I.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL,"Failed test "+I.getName());
			et.log(Status.FAIL,"Reason "+I.getThrowable());
			
			String path=Screenshot(d,I.getName());
			et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
		}
		
		else if(I.getStatus()==ITestResult.SKIP)
		{
			et.log(Status.SKIP, "Skippde test "+I.getName());
		}
		else if(I.getStatus()==ITestResult.SUCCESS)
		{
			et.log(Status.PASS,"Passed test "+I.getName());
		}
	}
	
	private String Screenshot(WebDriver d, String name) throws Exception {
		// TODO Auto-generated method stub
		
		File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		String path="./Screenshot/"+name+".png";
		
		FileHandler.copy(src, new File(path));
		
		
		return path;
	}


	@AfterTest
	public void end()
	{
		er.flush();
		d.close();
	}

}
