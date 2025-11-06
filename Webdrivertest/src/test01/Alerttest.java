package test01;

import java.io.File;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerttest {
	
	WebDriver d;
	
	@Before
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
		
	}
	
	@Test
	public void testing()
	{
		d.get("https://demo.guru99.com/test/delete_customer.php");
		d.findElement(By.name("cusid")).sendKeys("ABC");
		d.findElement(By.name("submit")).click();
		//d.switchTo().alert().accept();
		//d.switchTo().alert().dismiss();
		Alert a=d.switchTo().alert();
//		a.accept();
//		a.accept();
		String s=a.getText();
		System.out.println(s);
		
		File ss=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
	}

}
