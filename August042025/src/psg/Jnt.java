package psg;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Jnt {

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
	public void urltest()
	{
		d.get("https://www.google.com");
		d.manage().window().maximize();
		String act=d.getTitle();
		String exp="google";
		
		//d.findElement(By.name("q")).sendKeys("Honda new 200cc classic motor cycle launch in india",Keys.ENTER);
		WebElement txt=d.findElement(By.name("q"));
		txt.sendKeys("cars");
		txt.submit();
		
		
	}
	
	@After
	public void end()
	{
	//	d.close();
	}
}
