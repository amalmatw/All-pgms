package sp12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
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
		d.get("https://demo.automationtesting.in/Datepicker.html");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1() throws Exception 
	{
		
		d.findElement(By.id("datepicker1")).click();
		
		
		
		
		
		
		while(true)
		{
			WebElement my=d.findElement(By.xpath("//div[@class='ui-datepicker-title']/span[2]"));
			String actmy=my.getText();
			
			String expyr="2026";
			WebElement mm=d.findElement(By.xpath("//div[@class='ui-datepicker-title']/span[1]"));
			String actmm=mm.getText();
			String expmn="September";
			if(actmy.equals(expyr ) && actmm.equals(expmn) )
			{
				
				
					
				
				List<WebElement> dt=d.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td"));
				
				for(WebElement dd:dt)
				{
					String date=dd.getText();
					
					if(date.equals("18"))
					{
						dd.click();
						break;
					}
					
				}
				
				
				break;
			}
				
			
			else
			{
				d.findElement(By.xpath("//div[@class='ui-datepicker-header ui-widget-header ui-helper-clearfix ui-corner-all']/a[2]")).click();
			}
		}
	
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
