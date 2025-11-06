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

public class Reporttest {
	
	WebDriver d;
	ExtentHtmlReporter h;
	ExtentReports r;
	ExtentTest t;
	
	@BeforeTest
	public void browserload()
	{
		h=new ExtentHtmlReporter("./Report/Report2.html");
		h.config().setDocumentTitle("Automation Report");
		h.config().setReportName("One");
		h.config().setTheme(Theme.DARK);
		
		r=new ExtentReports();
		r.attachReporter(h);
		r.setSystemInfo("Browser", "Google Chrome");
		r.setSystemInfo("OS", "Windows 11");
		r.setSystemInfo("Version", "V2");
		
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
	
	@Test
	public void test01()
	{
		t=r.createTest("Login");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		d.findElement(By.xpath("//*[@id=\"__next\"]/div/main/main/section/header/div/div/div[1]/a[1]/div/button")).click();
		d.findElement(By.id("email")).sendKeys("amal@techfriar.com");
		d.findElement(By.id("password")).sendKeys("Admin@123,.");
		d.findElement(By.xpath("//*[@id=\"__next\"]/div/main/main/div/div/div[1]/div[2]/div/form/div[4]/div[1]/div/div/div/div/div/button")).click();
		d.findElement(By.xpath("//aside[@class='SideMenu_side-menu-container___bE2K side-menu-container   container-collapse']/div[3]/ul/li[5]")).click();
		
	}
	
	@Test
	public void test02()
	{
		t=r.createTest("Signup");
		d.findElement(By.xpath("//*[@id=\"__next\"]/div/main/main/section/header/div/div/div[1]/a[1]/div/button")).click();
		d.findElement(By.id("email")).sendKeys("amal@techfriar.com");
		
	}
	
	@AfterMethod
	public void reportgen(ITestResult I) throws IOException
	{
				
		if(I.getStatus()==ITestResult.FAILURE)
		{
			t.log(Status.FAIL, "Failed test :"+I.getName());
			t.log(Status.FAIL,"Reason: "+I.getThrowable());
			String path=Reporttest.shots(d,I.getName());
			t.addScreenCaptureFromPath(path);
		}
		else if(I.getStatus()==ITestResult.SUCCESS)
		{
			t.log(Status.PASS,"Success Test: "+I.getName());
		}
		else
		{
			t.log(Status.SKIP,"Skipped Test: "+I.getName());
		}
	}
	
	public static String shots(WebDriver d,String nm) throws IOException
	{
		File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		String dest= "./Report/"+nm+".png";
		FileHandler.copy(src,new File(dest));
		return dest;
	}
	
	
	@AfterTest
	public void finish()
	{
		r.flush();
		d.close();
	}

}
