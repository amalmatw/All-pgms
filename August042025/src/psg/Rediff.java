package psg;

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

public class Rediff {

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
	public void test01()
	{
		WebElement logo=d.findElement(By.xpath("//*[@title='Rediffmail']"));
		System.out.println("Is logo displayed ? "+logo.isDisplayed());
		
		WebElement button=d.findElement(By.xpath("//input[@type='button' and @value='Check availability']"));
		System.out.println("Is button enabled ? "+button.isEnabled());
		
		WebElement checkbox=d.findElement(By.xpath("//input[@type='checkbox']"));
		System.out.println("Is checkbox selected ? "+checkbox.isSelected());
		
		WebElement radiobutton=d.findElement(By.xpath("//div[@class='gender']/label[1]/input"));
		System.out.println("Is radiobutton selected ? "+radiobutton.isSelected());
		
		WebElement Day=d.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
		WebElement Month=d.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
		WebElement Year=d.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));	
		Select sl=new Select(Day);
		sl.selectByIndex(10);
		Select s2=new Select(Month);
		s2.selectByVisibleText("JUL");
		Select s3=new Select(Year);
		s3.selectByValue("1990");
		
		JavascriptExecutor js=(JavascriptExecutor)d;
	//	js.executeScript("window.scrollBy(0,250)", " ");
	//	js.executeScript("window.scrollBy(0,, null)
		
		
	}
	
	@AfterTest
	public void end()
	{
	//	d.close();
	}
}
