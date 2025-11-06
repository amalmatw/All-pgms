package pgms;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.Reporter;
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

public class Onv {
	
	WebDriver d;
	ExtentHtmlReporter h;
	ExtentReports r;
	ExtentTest t;
	
	
	
	@BeforeTest
	public void browser()
	{
		h=new ExtentHtmlReporter("./Report/NewReport.html");
		h.config().setDocumentTitle("Automation Report");
		h.config().setReportName("Oneview report");
		h.config().setTheme(Theme.DARK);
		
		r=new ExtentReports();
		r.attachReporter(h);
		r.setSystemInfo("Broser", "Chrome");
		r.setSystemInfo("OS", "Windows");
		r.setSystemInfo("version", "1.0");
		
			
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
		
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://oneview.techfriar.xyz/");
		d.manage().window().maximize();
	}
	
	@Test (priority =1)
	public void tests1()
	{
		t=r.createTest("login & visa");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		d.findElement(By.xpath("//*[@id=\"__next\"]/div/main/main/section/header/div/div/div[1]/a[1]/div/button")).click();
	//	Reporter.log("Located login button");
		d.findElement(By.id("email")).sendKeys("amal@techfriar.com");
	//	Reporter.log("entred email id");
		d.findElement(By.id("password")).sendKeys("Admin@123,.");
	//	Reporter.log("entered password");
		d.findElement(By.xpath("//*[@id=\"__next\"]/div/main/main/div/div/div[1]/div[2]/div/form/div[4]/div[1]/div/div/div/div/div/button")).click();
	//	Reporter.log("clicked button");
		d.findElement(By.xpath("//aside[@class='SideMenu_side-menu-container___bE2K side-menu-container   container-collapse']/div[3]/ul/li[5]")).click();
		
	}
	
	@Test (priority =2, enabled=true)
	public void tests2()
	{
		t=r.createTest("Signup");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		d.findElement(By.xpath("//*[@id=\"__next\"]/div/main/main/section/header/div/div/div[1]/a[1]/div/button")).click();
		d.findElement(By.id("password")).sendKeys("Admin@123,.");
		//d.findElement(By.id("email")).sendKeys("amal@techfrir.com");
		
	}
	
	@AfterMethod
	public void finals(ITestResult rslt) throws IOException
	{
		if(rslt.getStatus()==ITestResult.FAILURE)
		{
			t.log(Status.FAIL, "Test failed : "+rslt.getName());
			t.log(Status.FAIL, "Reason for failure: "+rslt.getThrowable());
			
			String path=Onv.Screenshotmethod(d,rslt.getName());
			t.addScreenCaptureFromPath(path);
			
		}
		else if(rslt.getStatus()==ITestResult.SUCCESS)
		{
			t.log(Status.PASS,"Success: "+rslt.getName() );
			
		}
		else
		{
			t.log(Status.SKIP,"Skipped: "+rslt.getName());
		}
	}	
		public static String Screenshotmethod(WebDriver d,String sc) throws IOException
		{
			 File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
			 String dest="./Shots/"+sc+".png";
			 FileHandler.copy(src, new File(dest));
			 return dest;
		}
	
		@AfterTest
		public void closed()
		{
			r.flush();
			d.close();
		}
	
}

