package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base01 {
	protected WebDriver  d;
	 ExtentSparkReporter etr;
	 protected ExtentReports er;
	 protected ExtentTest et;
	
	@BeforeTest
	public void setup()
	{
		
		
		etr=new ExtentSparkReporter("./Report/r1.html");
		etr.config().setDocumentTitle("Automation test");
		etr.config().setReportName("Functionality test");
		etr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(etr);
		er.setSystemInfo("Version", "1.0.0");
		er.setSystemInfo("Tested by", "Amal");
		er.setSystemInfo("OS", "Windows");
		er.setSystemInfo("Browser", "Chrome");
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	

}
