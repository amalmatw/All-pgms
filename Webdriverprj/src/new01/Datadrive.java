package new01;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Datadrive {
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
	
		 Reporter.log("Window handle");
		String ch=d.getWindowHandle();
		 System.out.println(ch);
		 WebDriver d2=d.switchTo().newWindow(WindowType.TAB);
		 d2.get("https://www.google.com");
		
		 
//		File f=new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\login.xlsx");
//		
//		FileInputStream f1=new FileInputStream(f);
//		
//		XSSFWorkbook wb=new XSSFWorkbook(f1);
//		
//		XSSFSheet sh=wb.getSheet("Sheet1");
//		
//		int last=sh.getLastRowNum();
//		
//		for(int i=1;i<=last;i++)
//		{
//			WebElement email=d.findElement(By.id("email"));
//			WebElement pass=d.findElement(By.id("pass"));
//			String user=sh.getRow(i).getCell(0).getStringCellValue();
//			String password=sh.getRow(i).getCell(1).getStringCellValue();
//			
//			email.clear();
//			email.sendKeys(user);
//			pass.clear();
//			pass.sendKeys(password);
//			d.findElement(By.name("login")).click();
//		}
//		

}
}