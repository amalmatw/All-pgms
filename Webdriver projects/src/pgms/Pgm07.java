package pgms;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm07 
{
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
		d.get("https://www.facebook.com");
		//String exp="Facebook";
//		
//		String act=d.getTitle();
//		
//		System.out.println(act);
//		if(act.equalsIgnoreCase(exp))
//		{
//			System.out.println("success");
//		}
//		else
//		{
//			System.out.println("fail");
//		}
		d.findElement(By.id("email")).sendKeys("abc@gmail.com");
		d.findElement(By.id("pass")).sendKeys("Admin123,.");
		d.findElement(By.name("login")).click();
		
	}
	
//	@After
//	public void finish()
//	{
//		d.close();
//	}

}
