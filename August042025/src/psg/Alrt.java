package psg;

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
	public void test01()
	{
		d.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
		Alert a=d.switchTo().alert();
		a.accept();
		d.findElement(By.xpath("//*[contains(text(),'Alert with OK & Cancel ')]")).click();
		d.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
		//a.accept();
		System.out.println(a.getText());
		a.dismiss();
		
		d.findElement(By.xpath("//*[contains(text(),'Alert with Textbox ')]")).click();
		d.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
		a.sendKeys("hello man");
		a.accept();
		
	}

}
