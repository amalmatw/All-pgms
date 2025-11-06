package pckg;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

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
		d.get("https://www.facebook.com/login/");
		d.manage().window().maximize();
	}
	
	@Test
	public void start() throws Exception
	{
		
		
		File f=new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\to attach\\loginid.xlsx");
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook w=new XSSFWorkbook(f1);
		XSSFSheet sh=w.getSheet("Sheet1");
		int count=sh.getLastRowNum();
		System.out.println(count);
		
		for(int i=1;i<count;i++)
		{
			String id=sh.getRow(i).getCell(1).getStringCellValue();
			String pa=sh.getRow(i).getCell(2).getStringCellValue();
			WebElement username=d.findElement(By.name("email"));
			WebElement pass=d.findElement(By.name("pass"));
			WebElement button=d.findElement(By.name("login"));
			username.clear();
			username.sendKeys(id);
			pass.clear();
			pass.sendKeys(pa);
			button.click();
		}
		
		
		
	}

}
