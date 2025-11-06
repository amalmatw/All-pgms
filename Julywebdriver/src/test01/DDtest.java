package test01;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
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

public class DDtest {
	
	WebDriver d;
	ExtentHtmlReporter ehr;
	ExtentReports er;
	ExtentTest et;
	
	
	@BeforeTest
	public void setup()
	{
		ehr=new ExtentHtmlReporter("./Reports/r1.html");
		ehr.config().setDocumentTitle("Autoreport");
		ehr.config().setReportName("fuctional");
		ehr.config().setTheme(Theme.DARK);
		
		er=new ExtentReports();
		er.attachReporter(ehr);
		er.setSystemInfo("Version", "1.0.0");
		er.setSystemInfo("Tested by", "Amal");
		er.setSystemInfo("Verified by", "Aswina");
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
	
	@Test
	public void test01() throws Exception
	{
		
		et=er.createTest("Login verification");
		File f=new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti deals\\admin.xlsx");
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet("Sheet1");
		
		int rcount=sh.getLastRowNum();
		
		System.out.println(rcount);
		
		for(int i=1;i<=rcount;i++)
		{
			
			
			String user=sh.getRow(i).getCell(1).getStringCellValue();
			String pass=sh.getRow(i).getCell(2).getStringCellValue();
			
			Actions act=new Actions(d);
		//	d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
			WebElement idf=d.findElement(By.name("email"));
			WebElement pss=d.findElement(By.name("password"));
			act.keyDown(idf, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
			act.keyDown(idf,Keys.DELETE).keyUp(Keys.DELETE);
			act.keyDown(pss, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
			act.keyDown(pss, Keys.DELETE).keyUp(Keys.DELETE);
			act.perform();
			d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			idf.sendKeys(user);
			pss.sendKeys(pass);
			d.findElement(By.xpath("//*[@type='button']")).click();
			
			XSSFCell cl=(XSSFCell)sh.getRow(i).createCell(3);
			if(d.getPageSource().contains("Verify OTP"))
			{
			cl.setCellValue("Pass");
			FileOutputStream fos=new FileOutputStream("C:\\\\Users\\\\Techfriar\\\\OneDrive\\\\Desktop\\\\New folder\\\\danti deals\\\\admin.xlsx");
			wb.write(fos);
			}
			else
			{
				cl.setCellValue("Fail");
				FileOutputStream fos=new FileOutputStream("C:\\\\Users\\\\Techfriar\\\\OneDrive\\\\Desktop\\\\New folder\\\\danti deals\\\\admin.xlsx");
				wb.write(fos);
			}
		}
		
	}
	
	@AfterMethod
	public void report(ITestResult I) throws Exception
	{
		if(I.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL,"Failed test"+I.getName());
			et.log(Status.FAIL,"Reason"+I.getThrowable());
			 String path=Screenshot(I.getName(),d);
			et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
		}
		else if(I.getStatus()==ITestResult.SKIP)
		{
			et.log(Status.SKIP,"Test skipped" +I.getName());
		}
		else if(I.getStatus()==ITestResult.SUCCESS)
		{
			et.log(Status.PASS,"Passed test"+I.getName());
		}
	}
	
	private String Screenshot(String name,WebDriver d) throws Exception {
		// TODO Auto-generated method stub
		
		File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		
		String path="./Screenshot/"+name+".png";
		
		FileHandler.copy(src, new File(path));
		return path;
	}

	@AfterTest
	public void end()
	{
		er.flush();
		d.close();
	}

}
