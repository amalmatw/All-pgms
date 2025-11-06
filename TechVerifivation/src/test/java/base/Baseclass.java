package base;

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
	
	protected WebDriver d;
	public ExtentSparkReporter ehr;
	public ExtentTest et;
	public ExtentReports er;
	
	
	@BeforeTest
	public void setup()
	{
		ehr=new ExtentSparkReporter("./Report/R1.html");
		ehr.config().setDocumentTitle("Automation Report");
		ehr.config().setReportName("Functionality test");
		ehr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(ehr);
		er.setSystemInfo("Version", "1.0.2");
		er.setSystemInfo("OS","Windows");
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
		d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	

}
