package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	
	WebDriver d;
	ExtentHtmlReporter ehr;
	ExtentReports er;
	ExtentTest et;
	
	@BeforeTest
	public void setup()
	{
		ehr= new ExtentHtmlReporter("./Report/r12.html");
		ehr.config().setDocumentTitle("Automation report");
		ehr.config().setReportName("Functional testing");
		ehr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(ehr);
		er.setSystemInfo("Version", "1.0.0");
		er.setSystemInfo("Tester", "Amal");
		er.setSystemInfo("OS", "Windows");
		er.setSystemInfo("Browser", "Chrome");
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}

}
