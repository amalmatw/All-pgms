package pckg;

import java.util.List;

import org.junit.After;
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
	public void start()
	{
		d.get("https://register.rediff.com/register/register.php?FormName=user_details");
		d.manage().window().maximize();
		WebElement dt=d.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		Select date=new Select(dt);
		date.selectByIndex(15);
		WebElement mn=d.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
		Select month=new Select(mn);
		month.selectByVisibleText("FEB");
		WebElement yr=d.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
		Select year=new Select(yr);
		year.selectByValue("2024");
		
		List<WebElement> dates=date.getOptions();
		System.out.println("Count of dates"+dates.size());
		
		List<WebElement> months=month.getOptions();
		System.out.println("Count of months"+months.size());
		
		List<WebElement> years=year.getOptions();
		System.out.println("Count of years"+years.size());
		
		WebElement logo=d.findElement(By.xpath("//img[@title='Rediff.com']"));
		System.out.println(logo.isDisplayed());
		
		WebElement button=d.findElement(By.xpath("//*[contains(@name,'btnchkavail')]"));
		System.out.println(button.isEnabled());
		
		WebElement box=d.findElement(By.xpath("//*[contains(@name,'chk_altemail')]"));
		System.out.println(box.isSelected());
	}
	
	@After
	public void finish()
	{
		d.close();
	}

}
