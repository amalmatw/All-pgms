package task;

import java.io.File;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Signup {
	
	WebDriver d;
	
	@Before
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
		d.manage().window().maximize();
		
	}
	
	@Test
	public void test() throws Exception
	{
		d.get("https://qa.manage.untask.techfriar.xyz/login");
	/*	d.findElement(By.xpath("//input[@id='emailID']")).sendKeys("monica@123.com");
		d.findElement(By.xpath("//input[@id='passwordID']")).sendKeys("Admin123,..");
		d.findElement(By.xpath("//button[@type='button']")).click();
		
		//signup
		d.findElement(By.xpath("//*[contains(text(),'Sign Up')]")).click();
		d.findElement(By.id("name")).sendKeys("John");
		d.findElement(By.id("emailID")).sendKeys("John@123.com");
		d.findElement(By.id("organization")).sendKeys("Tata");
		d.findElement(By.xpath("//button[@type='button']")).click();
		
		//password set
		Thread.sleep(8000);
		d.findElement(By.xpath("//*[@id='password']")).sendKeys("Admin123,..");
		d.findElement(By.xpath("//*[@id='cpassword']")).sendKeys("Admin123,..");
		d.findElement(By.xpath("//button[@type='button']")).click(); */
		
		//to login
		d.findElement(By.xpath("//input[@id='emailID']")).sendKeys("John@123.com");
		d.findElement(By.xpath("//input[@id='passwordID']")).sendKeys("Admin123,..");
		d.findElement(By.xpath("//button[@type='button']")).click();
		
		Reporter.log("login test");
		
		TakesScreenshot sc=(TakesScreenshot)d;
		File f= sc.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(f,new File("./screenshot/srn.png"));
		
		Reporter.log("Screenshot taken");
		
	}

}
