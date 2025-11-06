package test01;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdwn {
	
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
	public void testing()
	{
		d.get("https://register.rediff.com/register/register.php?FormName=user_details");
		d.manage().window().maximize();
		Select day=new Select(d.findElement(By.xpath("//*[contains(@name,'DOB_Day')]")));
		day.selectByIndex(5);
		Select month=new Select(d.findElement(By.xpath("//*[contains(@name,'DOB_Month')]")));
		month.selectByVisibleText("APR");
		Select year=new Select(d.findElement(By.xpath("//*[contains(@name,'DOB_Year')]")));
		year.selectByValue("2010");
		 
		List<WebElement> dy=day.getOptions();
		System.out.println(dy.size());
				
	}

}
