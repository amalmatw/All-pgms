package test01;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.logging.Log;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
//import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dnti {
	
	WebDriver d;
	ExtentHtmlReporter rptr;
	ExtentReports r;
	ExtentTest t;
	
	@BeforeTest
	public void setup()
	{
		rptr=new ExtentHtmlReporter("./Final/Report1.html");
		rptr.config().setDocumentTitle("Automation test report");
		rptr.config().setReportName("Danti Login Test");
		rptr.config().setTheme(Theme.DARK);
		
		r=new ExtentReports();
		r.attachReporter(rptr);
		r.setSystemInfo("Tester","Amal");
		r.setSystemInfo("Browser","Chrome");
		
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@Test
	public void url() throws Exception
	{
		t=r.createTest("Login");
		File f=new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\to attach\\loginid.xlsx");
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet("Sheet1");
		int n=sh.getLastRowNum();
	//	Reporter.log("Fetched value from excel sheet");
		for(int i=1;i<n;i++)
		{
			String user=sh.getRow(i).getCell(1).getStringCellValue();
			String pass=sh.getRow(i).getCell(2).getStringCellValue();
			d.get("https://staging.danti.techfriar.xyz/");
			d.manage().window().maximize();
			//System.out.println(d.getPageSource());
			d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			d.findElement(By.id("loginId")).clear();
			d.findElement(By.id("loginId")).sendKeys(user);
			d.findElement(By.xpath("//*[@type='button']")).click();
			Thread.sleep(3000);
			if(d.getPageSource().contains("Login ID"))
			{
				continue;
			}
			else
			{
				//Reporter.log("correct mail id")
				d.findElement(By.xpath("//input[@id='password']")).clear();
				d.findElement(By.xpath("//input[@id='password']")).sendKeys(pass);
				d.findElement(By.xpath("//*[@type='button']")).click();
			}
		}
	
		
	//	Reporter.log("Correct password entered");
		d.findElement(By.xpath("//*[@class='otpInutField_otpContainer__ld_e7']//div/input[1]")).sendKeys("1");
		d.findElement(By.xpath("//*[@class='otpInutField_otpContainer__ld_e7']//div/input[2]")).sendKeys("2");
		d.findElement(By.xpath("//*[@class='otpInutField_otpContainer__ld_e7']//div/input[3]")).sendKeys("3");
		d.findElement(By.xpath("//*[@class='otpInutField_otpContainer__ld_e7']//div/input[4]")).sendKeys("4");
		d.findElement(By.xpath("//*[@type='button']")).click();
	//	Reporter.log("Successfully logged in");
		String exp="https://staging.danti.techfriar.xyz/";
		Thread.sleep(5000);
		String act=d.getCurrentUrl();
		
		Assert.assertEquals(act, exp);
	}
	
	@AfterMethod
	public void report02(ITestResult rt) throws Exception
	{
		if(rt.getStatus()==ITestResult.FAILURE)
		{
			t.log(Status.FAIL,"Failed case"+ rt.getName());
			t.log(Status.FAIL, "Failure reason"+rt.getThrowable());
			String shotpath=Dnti.screenshot(d,rt.getName());
		    t.addScreenCaptureFromPath(shotpath);
			
		}
		
		else
		{
			t.log(Status.PASS,"Success case"+rt.getName());
		}
		
	}
	
	public static String screenshot(WebDriver d,String name) throws Exception
	{
		File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		String destin="./Sfolder/failed.jpg";
		FileHandler.copy(src, new File(destin));
		return destin;
		
		
	}
	
	@AfterTest
	public void complete()
	{
		d.close();
	r.flush();
	}
	

}
