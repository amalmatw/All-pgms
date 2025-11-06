package task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Timepick {

	WebDriver d;
	
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		//c.addArguments("-disable-notification");
		d=new ChromeDriver(c);
		
	}
	
	@BeforeMethod
	public void urlload()
	{
		d.get("https://demo.automationtesting.in/Datepicker.html");
		d.manage().window().maximize();
	}
	
	@Test
	public void test()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.findElement(By.xpath("//*[@id='datepicker1']")).click();
		
		String exp="December 2023";
		
		while(true)
		{
			String act=d.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
			if(act.equalsIgnoreCase(exp))
			{
				System.out.println("expected date");
				break;
			}
			else
			{
				System.out.println("diff date");
				d.findElement(By.xpath("//span[contains(text(),'Next')]")).click();
			}
		}
		// Reporter.log("month & year");
		List<WebElement> r=d.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td"));
		
		for(WebElement s:r)
		{
			String i=s.getText();
			
			if(i.equals("25"))
			{
				s.click();
			}
		}
		//Reporter.log("date");
	}
}
