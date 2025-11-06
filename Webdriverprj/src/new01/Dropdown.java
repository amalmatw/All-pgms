package new01;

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

public class Dropdown {
	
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
	public void start()
	{

		WebElement date=d.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
		WebElement month=d.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
		WebElement year=d.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
		
		Select s1=new Select(date);
		s1.selectByIndex(06);
		Select S2=new Select(month);
		S2.selectByVisibleText("APR");
		Select S3=new Select(year);
		S3.selectByValue("1990");
		
		List<WebElement> ss=s1.getOptions();
		
		System.out.println(ss.size());
		for(WebElement s4:ss)
		{
		
			System.out.println(s4.getText());
		}
		
		WebElement logo=d.findElement(By.xpath("//div[@class='logo']"));
		System.out.println(logo.isDisplayed());
		
		WebElement checkavail=d.findElement(By.xpath("//input[contains(@name,'btnchkavail')]"));
		System.out.println(checkavail.isEnabled());
		
		WebElement checkbox=d.findElement(By.xpath("//input[@type='checkbox']"));
		System.out.println(checkbox.isSelected());
		
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,500)"," ");
		
	}
	
	@AfterTest
	public void finish()
	{
		//d.close();
	}

}
