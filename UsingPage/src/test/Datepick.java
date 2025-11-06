package test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Datepick {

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
		d.get("https://www.expedia.co.in/");
		d.manage().window().maximize();
		
	}
	
	@Test
	public void test01()
	{
		d.findElement(By.xpath("//button[@name='EGDSDateRange-date-selector-trigger']")).click();
		String exp="November 2024";
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		//d.findElement(By.xpath("//div[@class='uitk-month uitk-month-double uitk-month-double-left']/table/tbody/tr[2]/td[4]")).click();
		
		while(true)
		{
			String act=d.findElement(By.xpath("//div[@class='uitk-month uitk-month-double uitk-month-double-left']/span")).getText();
			
		if(act.equals(exp))
		{
			System.out.println("Month found");
			break;
		}
		else
		{
			d.findElement(By.xpath("//*[@class='uitk-cal-controls']/div[2]")).click();
		}
		
		}
		
		List<WebElement> all=d.findElements(By.xpath("//div[@class='uitk-month uitk-month-double uitk-month-double-left']/table/tbody/tr/td"));
		
		for(WebElement req:all)
		{
			String act=req.getText();
			
			if(act.equals("18"))
			{
				req.click();
				System.out.println("1st date selected");
				
			}
			else if(act.equals("28"))
			{
				req.click();
				System.out.println("2nd date selected");
			}
			
		}
		
	}
}



