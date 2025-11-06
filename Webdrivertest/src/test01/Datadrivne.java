package test01;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Datadrivne {
	
	WebDriver d;
	
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
//	@BeforeMethod
//	public void url()
//	{
//		d.get("https://staging.danti.techfriar.xyz/");
//		d.manage().window().maximize();
//	}
	
	@Test
	public void test01() throws Exception
	{
		
		File f=new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\to attach\\loginid.xlsx");
		
		FileInputStream f1=new FileInputStream(f);
		
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		
		XSSFSheet sh=wb.getSheet("sheet1");
		
		int n=sh.getLastRowNum();
		
		System.out.println(n);
		
		for(int i=1; i<n; i++)
		{
			String id=sh.getRow(i).getCell(1).getStringCellValue();
			String pass=sh.getRow(i).getCell(2).getStringCellValue();
			d.get("https://staging.danti.techfriar.xyz/");
			d.manage().window().maximize();
			d.findElement(By.id("loginId")).clear();
			d.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
			d.findElement(By.id("loginId")).sendKeys(id);
			
			//d.findElement(By.id("loginId")).sendKeys("info@danti.com");
			d.findElement(By.xpath("//*[@type='button']")).click();
			WebElement t=d.findElement(By.xpath("//*[contains(text(),'Email is not registered with us.')]"));
			System.out.println(t.isDisplayed());
			
			if(t.isDisplayed())
			{
				continue;
			}
			else
			{
				System.out.println("Hi"); 
				d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(pass);
				d.findElement(By.xpath("//*[@type='button']")).click();
			}
//			if(d.getPageSource().contains("Password"))
//			{
//				System.out.println("Hi"); 
////				Thread.sleep(3000);
//				
////			d.findElement(By.xpath("//*[@id=\"password\"]")).clear();
//			d.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(pass);
//			d.findElement(By.xpath("//*[@type='button']")).click();
////				d.findElement(By.id("password")).clear();
////				d.findElement(By.id("password")).sendKeys(pass);
////				d.findElement(By.xpath("//*[@type='button']")).click();
//				
//		}
		
			
			
			
			
		}
		
		
	}

}
