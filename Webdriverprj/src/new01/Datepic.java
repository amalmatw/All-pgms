package new01;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Datepic {
	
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
		d.get("https://demos.telerik.com/kendo-ui/datetimepicker/index");
		d.manage().window().maximize();
	}
	
	@Test
	public void testing() throws Exception 
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,250)", " ");
		d.findElement(By.xpath("//span[@class='k-datetimepicker k-input k-input-solid k-input-md k-rounded-md']/button[1]")).click();	
		
		//year selection.
		d.findElement(By.xpath("//*[contains(text(),'June 2025')]")).click();
	
		
		String expyear="2084";
		
		while(true)
		{
			WebElement year=d.findElement(By.xpath("//div[@class='k-header k-hstack']/span[2]"));
			String act=year.getText();
		if(!act.equals(expyear))
		{
		
		d.findElement(By.xpath("//div[@id='datetimepicker_dateview']/div/div/span[3]")).click();
		
		}
		else
		{
			break;
		}
		}
		
		//month selection
		String expmonth="Jul";
		List<WebElement> months=d.findElements(By.xpath("//tbody[@class='k-calendar-tbody']/tr/td"));
		
		for(WebElement mnth:months)
		{
			if(mnth.getText().equals(expmonth))
			{
								
				mnth.click();
			}
		}
		//date selection`
		String expdate="15";
		List<WebElement> date=d.findElements(By.xpath("//tbody[@class='k-calendar-tbody']/tr/td"));
		
		for(WebElement dt:date)
		{
			try
			{
			if(dt.getText().equals(expdate))
			{
				dt.click();
			}
			}
			catch(StaleElementReferenceException e)
			{
				date=d.findElements(By.xpath("//tbody[@class='k-calendar-tbody']/tr/td"));
			}
		}
	//	Thread.sleep(3000);
		//d.findElement(By.xpath("//span[@class='k-datetimepicker k-input k-input-solid k-input-md k-rounded-md']/button[2]/span[1]")).click();
		d.findElement(By.xpath("//button[@aria-label='Open the time view']")).click();
		Thread.sleep(3000);
		List<WebElement> time=d.findElements(By.xpath("//div[@class='k-list-content']/ul/li"));
		String exptm="8:30 AM";
		for(WebElement tm:time)
		{
			try
			{
				if(tm.getText().equals(exptm))
				{
					tm.click();
				}
			}
			catch(StaleElementReferenceException e)
			{
				time=d.findElements(By.xpath("//div[@class='k-list-content']/ul/li"));
			}
		}
	
	}

}
