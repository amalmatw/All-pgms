package psg;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DDtest {
	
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
		d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1()
	{
		String path="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\Test01.xlsx";
		String sheet="Sheet1";
		
		WebElement user=d.findElement(By.name("email"));
		WebElement pass=d.findElement(By.name("password"));
		try
		{
		File f=new File(path);
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet(sheet);
		
		int count=sh.getLastRowNum();
		
		for(int i=1;i<=count;i++)
		{
			String userid=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			Actions act=new Actions(d);
			act.keyDown(user, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
			act.sendKeys(Keys.DELETE);
			act.keyDown(pass, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
			act.sendKeys(Keys.DELETE);
			act.perform();
			user.sendKeys(userid);
			pass.sendKeys(password);
			d.findElement(By.xpath("//button[@type='button']")).click();
			
		}
		
		System.out.println(d.getCurrentUrl());
		//d.navigate().back();
		d.navigate().refresh();
		d.navigate().to("https:www.google.com");
		d.navigate().back();
		d.navigate().forward();
		System.out.println(d.getCurrentUrl());
		
		
	}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	

}
}