package pgm;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.testng.ITestResult;
//import org.testng.Reporter;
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

public class Login {

	WebDriver d;
	ExtentHtmlReporter ext;
	ExtentReports rpt;
	ExtentTest tst;
	
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
		
		ext=new ExtentHtmlReporter("./Report/rp1.html");
		ext.config().setDocumentTitle("Automatio");
		ext.config().setReportName("loginpagereport");
		ext.config().setTheme(Theme.DARK);
		rpt=new ExtentReports();
		rpt.setSystemInfo("Browser","Chrome");
		rpt.setSystemInfo("os", "Windows 11");
		rpt.setSystemInfo("Tester","Amal");
		
		
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://qa.manage.untask.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	@Test
	public void test()
	{
		tst=rpt.createTest("Logintest");
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.findElement(By.name("emailID")).sendKeys("john@123.com");
		d.findElement(By.name("passwordID")).sendKeys("Admin123,..");
		d.findElement(By.xpath("//button[@type='button']")).click();
		
		//Reporter.log("login test");
	}
	
	@AfterMethod
	public void reportgeneration(ITestResult result)
	{
	if(result.getStatus()==ITestResult.FAILURE)
	{
		tst.log(Status.FAIL,"test case failed: "+result.getName());
		tst.log(Status.FAIL,"Reson for failure: "+result.getThrowable());
		
		
		
	}
	else if(result.getStatus()==ITestResult.SKIP)
	{
		tst.log(Status.SKIP,"test case skipped: "+result.getName());
	}
	else if(result.getStatus()==ITestResult.SUCCESS)
	{
		tst.log(Status.PASS,"test case passed: "+result.getName());
	}
	}
	
	@AfterTest
	public void end()
	{
		ext.flush();
	}
	
}
