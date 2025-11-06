package sp12;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.sdk.logs.data.Body.Type;

public class Ddtest3 {
	WebDriver d;

	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://staging.danti.search.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		String path="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\searchlogin.xlsx";
		String sheet="Sheet1";
		
		WebElement userid=d.findElement(By.xpath("//div[@id='email']/div/input"));
		WebElement pass=d.findElement(By.xpath("//div[@id='password']/div/div/input"));
		WebElement button=d.findElement(By.xpath("//div[@class='login-form_loginFormActions__w2YX5']/button"));
		
		Actions act=new Actions(d);
		
		try
		{
		File f=new File(path);
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet(sheet);
		
		int rowcount=sh.getLastRowNum();
		
		for(int i=1;i<=rowcount;i++)
		{
			String id=sh.getRow(i).getCell(0).getStringCellValue();
			String ps=sh.getRow(i).getCell(1).getStringCellValue();
			
			act.keyDown(userid,Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
			act.sendKeys(Keys.DELETE);
			act.keyDown(pass, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
			act.sendKeys(Keys.DELETE);
			act.perform();
			
			userid.sendKeys(id);
			pass.sendKeys(ps);
			button.click();
			
		}
	
		d.navigate().to("https://www.google.com");
		d.navigate().back();
		d.navigate().forward();
		d.navigate().refresh();
		
	}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
}
	
	@AfterMethod
	public void report()
	{
		System.out.println("Report");
		
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}
	
}
