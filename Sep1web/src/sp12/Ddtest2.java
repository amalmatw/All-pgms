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
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.sdk.logs.data.Body.Type;

public class Ddtest2 {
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
	@DataProvider(name= "credentials")
	public Object[][] getData()
	{
		return new Object[][]
				{
			{"info@danti.com", "Admin123"},
			{"rocky@email.com","Admin123,."}
				};
		
	}
	
	@Test(dataProvider ="credentials")
	public void login(String username,String password)
	{
		
		
		WebElement userid=d.findElement(By.xpath("//div[@id='email']/div/input"));
		WebElement pass=d.findElement(By.xpath("//div[@id='password']/div/div/input"));
		WebElement button=d.findElement(By.xpath("//div[@class='login-form_loginFormActions__w2YX5']/button"));
		
		Actions act=new Actions(d);
		
	
			
			userid.sendKeys(username);
			pass.sendKeys(password);
			button.click();
			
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
