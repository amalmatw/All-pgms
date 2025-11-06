package test01;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Isenabl {
	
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
		//d.get("https://stage.danti.deals.techfriar.xyz/register");
		d.get("https://www.thehindu.com/");
		d.manage().window().maximize();
	}
	
	@Test (enabled=false)
	public void test01()
	{
		WebElement checkbox=d.findElement(By.xpath("//input[@type='checkbox']"));
	System.out.println(checkbox.isSelected());	
	
	WebElement button=d.findElement(By.xpath("//div[@class='appButton registration_applyBtn__3p__l']/button"));
	System.out.println(button.isEnabled());
	
	WebElement logo=d.findElement(By.xpath("//h1[@class='ant-typography css-ni1kz0']"));
	System.out.println(logo.isDisplayed());
	
	}
	
	@Test 
	public void test02()
	{
		JavascriptExecutor js=(JavascriptExecutor)d;
		//js.executeScript("window.scrollBy(0,500)", " ");
//		
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight");
//		
//		js.executeScript("arguments[0].scrollIntoview();",webElement);
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
