package test01;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Refrsh {
	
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
	public void testing() throws InterruptedException
	{
		d.get("https://staging.danti.techfriar.xyz/login");
		d.manage().window().maximize();
		d.findElement(By.id("loginId")).sendKeys("info@danti.com");
		d.findElement(By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div[2]/div[2]/button")).click();
		Thread.sleep(5000);
		d.findElement(By.xpath("//input[@id='password']")).sendKeys("Admin123,.");
		d.findElement(By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div[3]/button")).click();
		d.findElement(By.xpath("//input[@aria-label='Please enter OTP character 1']")).sendKeys("1");
		d.findElement(By.xpath("//input[@aria-label='Please enter OTP character 2']")).sendKeys("2");
		d.findElement(By.xpath("//input[@aria-label='Please enter OTP character 3']")).sendKeys("3");
		d.findElement(By.xpath("//input[@aria-label='Please enter OTP character 4']")).sendKeys("4");
		d.findElement(By.xpath("//button[@type='button']")).click();
		
	}
	
//	@After
//	public void close()
//	{
//		d.close();
//	}

}
