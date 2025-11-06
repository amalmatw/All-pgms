package testpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {

	WebDriver d;
    ExtentSparkReporter s;
    ExtentReports r;
    ExtentTest t;
   
    
	@BeforeTest
	public void browser()
	{
		s=new ExtentSparkReporter("./Report/r1.html");
		s.config().setDocumentTitle("Automation Report");
		s.config().setReportName("Danti");
		s.config().setTheme(Theme.DARK);
		
		r=new ExtentReports();
		r.attachReporter(s);
		r.setSystemInfo("OS", "Windows");
		r.setSystemInfo("Browser", "Google Chrome");
		r.setSystemInfo("Version", "Phase 1");
		
	
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://qa.danti.techfriar.xyz/contacts");
		d.manage().window().maximize();
	}
	
}
