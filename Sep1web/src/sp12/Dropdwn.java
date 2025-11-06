package sp12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdwn {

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
		d.get("https://register.rediff.com/register/register.php?FormName=user_details");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1() 
	{
		WebElement date=d.findElement(By.xpath("//Select[contains(@name,'DOB_Day')]"));
		WebElement month=d.findElement(By.xpath("//Select[contains(@name,'DOB_Month')]"));
		WebElement year=d.findElement(By.xpath("//Select[contains(@name,'DOB_Year')]"));
		
		Select dt=new Select(date);
		dt.selectByIndex(12);
		
		Select mn=new Select(month);
		mn.selectByVisibleText("JUN");
		
		Select yr=new Select(year);
		yr.selectByValue("2001");
		
		List<WebElement> dat=dt.getOptions();
		
		//int count=0;
		
		System.out.println(dat.size());
//		for(WebElement dtt:dat)
//		{
//			count=count+1;
//			
//			System.out.println(dtt.getText());
//		}
//		
//		System.out.println(count);
		
		WebElement logo=d.findElement(By.xpath("//*[@title='Rediffmail']"));
		System.out.println(logo.isDisplayed());
		WebElement button=d.findElement(By.xpath("//*[@value='Check availability']"));
		System.out.println(button.isEnabled());
		WebElement checkbox=d.findElement(By.xpath("//*[@type='checkbox']"));
		System.out.println(checkbox.isSelected());
		
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,400)", " ");
		}
	@AfterTest
	public void end()
	{
		//d.close();
	}
}
