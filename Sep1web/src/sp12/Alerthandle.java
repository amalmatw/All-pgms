package sp12;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerthandle {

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
		d.get("https://demo.automationtesting.in/Alerts.html");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1() throws Exception
	{
//		d.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
//		Alert a=d.switchTo().alert();
//		a.accept();
//		
//		d.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[2]")).click();
//		d.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
//		System.out.println(a.getText());
//		a.dismiss();
//	
//		
//		d.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[3]")).click();
//		d.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
//		a.sendKeys("Tom");
//		a.accept();
		
		File s1=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File("./Scrnsht/abc.png"));
		
		WebElement button=d.findElement(By.xpath("//button[@onclick='alertbox()']"));
		File s2=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s2, new File("./Scrnsht/abcd.png"));
		
	}
	
}
