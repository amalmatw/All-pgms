package test01;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Resp {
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
		d.get("https://www.danti.io/");
		d.manage().window().maximize();
		boolean s=d.findElement(By.xpath("//div[@id='logo-wrapper']/div/div/a/img")).isDisplayed();
		
		if(s)
		{
			System.out.println("is displayed");
		}else
		{
			System.out.println("not displayed");
			
		}
		boolean t=d.findElement(By.xpath("//*[@id='page']/section/div[1]/div[3]/a[1]")).isEnabled();
		
		if(t)
		{
			System.out.println("button enabled");
		}
		else
		{
			System.out.println("disabled");
		}
		
		
		JavascriptExecutor js=(JavascriptExecutor)d;
//		js.executeScript("window.scrollBy(0,250)","");
		d.findElement(By.xpath("//*[@id='page']/section/div[1]/div[3]/a[1]")).click();
		
	//	js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//		Thread.sleep(5000);
		WebElement r=d.findElement(By.xpath("//input[@id='updateinfo']"));
		js.executeScript("arguments[0].scrollIntoView();",r);
		
		
//		boolean c=d.findElement(By.xpath("//input[@id='updateinfo']")).isSelected();
//		
//		if(c)
//		{
//			System.out.println("is selected");
//		}
//		else
//		{
//			System.out.println("not selected");
//		}
//		
		
	}
	
	@After
	public void close()
	{
	//	d.close();
	}

}
