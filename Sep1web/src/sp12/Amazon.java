package sp12;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amazon {
	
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
		d.get("https://www.amazon.in/");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1()
	{
		d.findElement(By.id("twotabsearchtextbox")).sendKeys("Mobiles", Keys.ENTER);
		d.findElement(By.xpath("//div[@id='nav-xshop-container']/div/ul/li[10]")).click();
		d.findElement(By.id("nav-cart")).click();
		d.findElement(By.xpath("//div[@id='nav-tools']/div[2]")).click();
		d.findElement(By.name("email")).sendKeys("abc@email.com");
		d.findElement(By.xpath("//input[@class='a-button-input']")).click();
		d.navigate().back();
		d.navigate().back();
		d.findElement(By.xpath("//div[@id='nav-main']/div[1]")).click();
		
	}

}
