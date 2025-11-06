package psg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Cpypste {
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
		d.get("https://staging.danti.search.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1()
	{
		WebElement email=d.findElement(By.xpath("//div[@id='email']/div/input"));
		email.sendKeys("rocky@email.com");
		WebElement pass=d.findElement(By.xpath("//div[@id='password']/div/div/input"));
		//pass.sendKeys("Admin123,.");
	//	d.findElement(By.xpath("//div[@class='login-form_loginFormActions__w2YX5']/button")).click();
		Actions act=new Actions(d);
		act.keyDown(email, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.keyDown(email, Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL);
		act.keyDown(pass, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
	}
}
