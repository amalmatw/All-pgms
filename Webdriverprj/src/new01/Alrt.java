package new01;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alrt {
	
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
	public void start()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		d.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
		
		Alert a=d.switchTo().alert();
		a.accept();
		
		d.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[2]")).click();
		d.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
		Alert b=d.switchTo().alert();
	//	b.accept();
		b.dismiss();
		
		d.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[3]")).click();
		d.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		Alert f=d.switchTo().alert();
		System.out.println(f.getText());
		f.sendKeys("hi");
		f.accept();
		
		
	}
	

}
