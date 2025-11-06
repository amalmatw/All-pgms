package pgms;

import java.util.Scanner;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class pgm10rev {

	WebDriver d;
	
	@Before
	public void setup()
	{
		
			WebDriverManager.edgedriver().setup();
			d=new EdgeDriver();
			
	}
	@Test
	public void test()
	{
		d.get("https://demo.guru99.com/test/delete_customer.php");
		d.manage().window().maximize();
		d.findElement(By.name("cusid")).sendKeys("1236");
		d.findElement(By.name("submit")).click();
		Alert x= d.switchTo().alert();
		x.accept();
	}
	@After
	public void finish()
	{
		
	}
}
