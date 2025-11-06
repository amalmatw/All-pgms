package new01;


import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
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


public class Assrt {
	 WebDriver d;
	 ExtentHtmlReporter ehr;
	 ExtentReports er;
	 ExtentTest et;
	
	 @BeforeTest
	 public void setup()
	 {
		 ehr=new ExtentHtmlReporter("./Report/newr1.html");
		 ehr.config().setDocumentTitle("Automation test");
		 ehr.config().setReportName("Title verification");
		 ehr.config().setTheme(Theme.DARK);
		 
		 er=new ExtentReports();
		 er.attachReporter(ehr);
		 er.setSystemInfo("Tester", "Amal");
		 er.setSystemInfo("Browser", "Chrome");
		 er.setSystemInfo("Os", "Windows");
		 
		 WebDriverManager.chromedriver().setup();
		 ChromeOptions c=new ChromeOptions();
		 c.addArguments("--remote-allow-origins=*");
		 c.addArguments("--disable-notifications");
		 d=new ChromeDriver(c);
	 }
	 
	 @BeforeMethod
	 public void url()
	 {
		 d.get("https://stackoverflow.com/questions/34343423/disable-chrome-notifications-selenium");
		 d.manage().window().maximize();
	 }
	 
	 @Test
	 public void start()
	 {
		 et=er.createTest("Title verification");
		 String act=d.getTitle();
		 String exp="Google";
		 
//		 if(act.equalsIgnoreCase(exp))
//		 {
//			 System.out.println("success");
//		 }
//		 
//	 
//		 WebElement Button=d.findElement(By.xpath("//div[@class='FPdoLc lJ9FBc']/center/input[1]"));
//		 Assert.assertFalse(Button.isEnabled(),"Failed");
//		 
       Assert.assertEquals(exp,act,"Title verification failed");
//		System.out.println("Hello");
	 }
	 
	 @AfterMethod
	 public void reportgen(ITestResult I) throws Exception
	 {
		 if(I.getStatus()==ITestResult.FAILURE)
		 {
			et.log(Status.FAIL,"Failed test"+ I.getName());
			et.log(Status.FAIL," Failure reason"+I.getThrowable());
			
			String destination=Assrt.screensht(d, I.getName());
			System.out.println(destination);
			
			et.addScreenCaptureFromPath(new File(destination).getAbsolutePath());
		 }
		 else if(I.getStatus()==ITestResult.SKIP)
		 {
			 et.log(Status.SKIP, "Skipped test"+I.getName());
		 }
		 else if(I.getStatus()==ITestResult.SUCCESS)
		 {
			 et.log(Status.PASS, "Passed test"+I.getName());
		 }
		 
	 }
	 
	 public static String screensht(WebDriver d,String name) throws Exception
	 {
		File src= ((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		
		String path="./Sshot/"+name+".png";
		FileHandler.copy(src, new File(path));
		return path;
	 }
	 
	 
	 
	 @AfterTest
	 public void complete()
	 {
		 er.flush();
		 d.close();
	 }

}
