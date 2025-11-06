package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {
	
	protected WebDriver d;
	ExtentHtmlReporter ehr;
	protected ExtentReports er;
	protected ExtentTest et;
	
	@BeforeTest
	public void setup()
	{
		ehr=new ExtentHtmlReporter("./Report/R01.html");
		ehr.config().setDocumentTitle("Functionality Test");
		ehr.config().setReportName("Danti deals");
		ehr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(ehr);
		er.setSystemInfo("Version", "1.0.0");
		er.setSystemInfo("Browser", "Chrome");
		er.setSystemInfo("OS", "Windows");
		er.setSystemInfo("Tester","Amal");
		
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
