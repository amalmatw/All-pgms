package pgms;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DDtest {
	
	WebDriver d;
	
	@BeforeTest
	public void browser()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		c.addArguments("--disable-notification");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void urlset()
	{
		d.get("https://admin.oneview.techfriar.xyz/authentication/login");
		//d.get("https://www.facebook.com/login.php/");
		d.manage().window().maximize();
	}
	
	@Test
	public void testing() throws IOException
	{
		File f=new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\Test01.xlsx");
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet s=wb.getSheet("Sheet1");
		System.out.println(s.getLastRowNum());
		
		for(int i=1;i<=s.getLastRowNum();i++)
		{
			String user=s.getRow(i).getCell(0).getStringCellValue();
			String pass=s.getRow(i).getCell(1).getStringCellValue();
			
			d.findElement(By.id("email")).clear();
			System.out.println(user);
			d.findElement(By.id("email")).sendKeys(user);
			//d.findElement(By.id("password")).clear();;
			d.findElement(By.id("pass")).clear();;
			System.out.println(pass);
			//d.findElement(By.id("password")).sendKeys(pass);
			d.findElement(By.id("pass")).sendKeys(pass);
		//	d.findElement(By.xpath("//button[@type='submit']")).click();
			d.findElement(By.name("login")).click();
			
		}
		
	/*	d.navigate().to("https://www.google.com");
		d.findElement(By.name("q")).sendKeys("cars",Keys.ENTER);
		d.navigate().back();
		d.navigate().forward();
		d.navigate().refresh();*/
		
		
	}

}
