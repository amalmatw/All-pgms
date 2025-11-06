package pckg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Googlej {
	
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
	public void start()
	{
		d.get("https://www.google.co.in/");
		String act=d.getTitle();
		String exp="google";
		
		System.out.println(act.equals(exp));
		System.out.println(act.equalsIgnoreCase(exp));
		
	//	d.findElement(By.name("q")).sendKeys("Car",Keys.ENTER);
		
		//d.findElement(By.name("btnK")).click();
		WebElement c=d.findElement(By.name("q"));
		c.sendKeys("car");
		c.submit();
	}
	
	@After
	public void finish()
	{
		//d.close();
	}
}
