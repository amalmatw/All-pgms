package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass {
	
	protected WebDriver d;
	 ExtentSparkReporter esr;
	protected ExtentReports er;
	protected ExtentTest et;
	
	@BeforeTest
	public void setup()
	{
		esr=new ExtentSparkReporter("./Rport/R1.html");
		esr.config().setDocumentTitle("Automation Report");
		esr.config().setReportName("Functional Test");
		esr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(esr);
		er.setSystemInfo("Tester","Amal");
		er.setSystemInfo("Version", "1.0.0");
		er.setSystemInfo("OS","Windows");
		er.setSystemInfo("Browser", "Chrome");
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}

}
