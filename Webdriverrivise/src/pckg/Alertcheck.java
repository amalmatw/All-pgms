package pckg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alertcheck {
	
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
	public void start() throws Exception
	{
		d.get("https://demo.automationtesting.in/Alerts.html");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//d.findElement(By.xpath("//*[contains(text(),'click the button to display an  alert box:')]")).click();
//d.switchTo().alert().accept();
//d.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[2]")).click();
//d.findElement(By.xpath("//*[contains(text(),'click the button to display a confirm box ')]")).click();
//Alert a=d.switchTo().alert();	
////a.accept();
//a.dismiss();
//d.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[3]")).click();
//d.findElement(By.xpath("//*[contains(text(),'click the button to demonstrate the prompt box')]")).click();
//Alert b=d.switchTo().alert();
//b.sendKeys("tom");
////b.accept();
//b.dismiss();
		//pagescreenshot
		File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		
		//FileHandler.copy(src,new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\to attach\\Pagescreen.png"));

FileHandler.copy(src, new File("./Shots//sss.png"));

 WebElement f=d.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[2]"));
   File st=f.getScreenshotAs(OutputType.FILE);
   FileHandler.copy(st,new File("./Shots//ele.png"));

	}

}
