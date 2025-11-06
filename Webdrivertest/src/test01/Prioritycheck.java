package test01;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Prioritycheck {
	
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
	public void urlopen()
	{
		d.get("https://staging.danti.techfriar.xyz/login");
		d.manage().window().maximize();
		d.findElement(By.id("loginId")).sendKeys("info@danti.com");
		d.findElement(By.xpath("//*[@type='button']")).click();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		d.findElement(By.xpath("//*[@name='password']")).sendKeys("Admin123,.");
		d.findElement(By.xpath("//*[@type='button']")).click();	
		d.findElement(By.xpath("//div[@class='otpInutField_otpContainer__ld_e7']/div/input[1]")).sendKeys("1");
		d.findElement(By.xpath("//div[@class='otpInutField_otpContainer__ld_e7']/div/input[2]")).sendKeys("2");
		d.findElement(By.xpath("//div[@class='otpInutField_otpContainer__ld_e7']/div/input[3]")).sendKeys("3");
		d.findElement(By.xpath("//div[@class='otpInutField_otpContainer__ld_e7']/div/input[4]")).sendKeys("4");
		d.findElement(By.xpath("//*[@type='button']")).click();	
		
	}
	
	@Test 
	public void Assetadd() throws Exception
	{
		//d.manage().timeouts().implicitlyWait(Duration.ofSeconds(240));
		Thread.sleep(5000);
		Thread.sleep(5000);
		d.findElement(By.xpath("//div[@class='pageTitle_pageTitle__k9f6t d-flex gap-3 align-items-center']/div")).click();
		
	}

}
