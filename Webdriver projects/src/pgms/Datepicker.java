package pgms;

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

public class Datepicker {

	WebDriver d;
	
	@BeforeTest
	public void browser()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void urlset()
	{
		d.get("https://www.expedia.co.in/");
		d.manage().window().maximize();
	}
	
	@Test
	public void test01()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		d.findElement(By.xpath("//*//*[@id=\"multi-product-search-form-1\"]/div/div/div[1]/ul/li[2]/a/span")).click();
		d.findElement(By.xpath("//*[@id=\"FlightSearchForm_ROUND_TRIP\"]/div/div[2]/div/div/div/div/button")).click();
		
		
		while(true)
		{
			String exp="August 2024";
			String act=d.findElement(By.xpath("//div[@class='uitk-calendar uitk-calendar-day-selection-circle uitk-no-gridlines']/div/span")).getText();
		System.out.println(act);
		if(exp.equals(act))
		{
			System.out.println("desired month");
			List <WebElement> dt=d.findElements(By.xpath("//*[@id=\"FlightSearchForm_ROUND_TRIP\"]/div/div[2]/div/section/div[2]/div/div/div[3]/div/div[1]/table/tbody/tr/td/div"));
			
			for(WebElement r:dt)
			{
				String s=r.getText();
				
				if(s.equals("15"))
				{
					r.click();
					System.out.println("date selected");
				}
			}
			break;
		}
		else
		{
			//d.findElement(By.xpath("//*[@id=\"app-layer-uitk-date-selector-dialog-default\"]/section/div[3]/div/div/div/div[1]/table/tbody/tr[5]/td[3]")).click();
			
		    
		     d.findElement(By.xpath("//*[@id=\"FlightSearchForm_ROUND_TRIP\"]/div/div[2]/div/section/div[2]/div/div/div[2]/button")).click();
		}
			
		}
		}
	
	
}
