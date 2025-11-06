package psg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Waitest {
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
		d.get("https://www.amazon.in/");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1()
	{
		d.findElement(By.id("twotabsearchtextbox")).sendKeys("Mobiles",Keys.ENTER);
		d.findElement(By.xpath("//*[@class='nav-ul']/li[11]")).click();
		//d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait=new WebDriverWait(d,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.alertIsPresent());
		
		
		d.findElement(By.id("nav-cart")).click();
		d.findElement(By.xpath("//div[@id='nav-tools']/div[2]")).click();
		d.findElement(By.name("email")).sendKeys("abcd@email.com");
		d.findElement(By.xpath("//input[@type='submit']")).click();
		d.navigate().back();
		d.navigate().back();
		d.findElement(By.xpath("//div[@id='nav-main']/div[1]")).click();
	}
}
