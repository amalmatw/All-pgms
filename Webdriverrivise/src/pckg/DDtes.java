package pckg;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DDtes {
	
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
	d.get("https://www.facebook.com");
	
		d.manage().window().maximize();
	}
	
	@Test
	public void testin() throws Exception
	{
		WebElement email=d.findElement(By.id("email"));
		WebElement pass=d.findElement(By.id("pass"));
		
		File f=new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\login.xlsx");
		
		FileInputStream f1=new FileInputStream(f);
		
		XSSFWorkbook w=new XSSFWorkbook(f1);
		
		XSSFSheet sh=w.g
		
	}

}
