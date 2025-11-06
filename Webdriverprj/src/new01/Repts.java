package new01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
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

public class Repts {
	WebDriver d;
	ExtentHtmlReporter ext;
	ExtentTest et;
	ExtentReports er;
	
	@BeforeTest
	public void setup()
	{
		ext = new ExtentHtmlReporter("./Report/Ri.html");
		ext.config().setDocumentTitle("Automation");
		ext.config().setReportName("Functional test");
		ext.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(ext);
		er.setSystemInfo("Tester", "Amal");
		er.setSystemInfo("Version", "1.0.0");
		er.setSystemInfo("OS","Window");
		er.setSystemInfo("Browser","Chrome");
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-alloe-origins=*");
		d=new ChromeDriver(c);
		
		
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.google.com");
		d.manage().window().maximize();
	}
	
	@Test
	public void start()
	{
		et=er.createTest("title verification");
		d.getTitle();
	}
	@AfterMethod
	public void rr(ITestResult result)
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL, "Failed Case:"+result.getName());
			et.log(Status.FAIL, "reason"+result.getThrowable());
		}
	}
	
	@AfterTest
	public void end()
	{
		er.flush();
	}

}
