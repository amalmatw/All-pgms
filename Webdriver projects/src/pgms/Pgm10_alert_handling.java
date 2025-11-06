package pgms;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm10_alert_handling {
	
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
		d.findElement(By.name("cusid")).sendKeys("1134");
		d.findElement(By.name("submit")).click();
		
		//to handle alert -accept
		//d.switchTo().alert().accept();
		//to handle alert -reject
		//d.switchTo().alert().dismiss();
		Alert a=d.switchTo().alert();
		String s= a.getText();
		System.out.println(s);
		
	}
	
	@After
	public void close()
	{
	//	d.close();
	}

}
