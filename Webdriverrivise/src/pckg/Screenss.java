package pckg;

import java.io.File;
import java.io.IOException;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Screenss {
	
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
	public void testing() throws Exception
	{
		d.get("https://www.google.co.in");
		d.manage().window().maximize();
		
		//page screenshot
		
		File ps=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		
		FileHandler.copy(ps, new File("./Shots//page1.png"));
		
		//element screenshot
		
		WebElement c=d.findElement(By.xpath("//img[@class='lnXdpd']"));
		
		File es=c.getScreenshotAs(OutputType.FILE);
		
		FileHandler.copy(es, new File("./Shots//ele1.png"));
		
	}
	
	@After
	public void end()
	{
		d.close();
	}

}
