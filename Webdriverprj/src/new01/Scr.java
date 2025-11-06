package new01;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scr {
	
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
		d.get("https://www.google.com");
		d.manage().window().maximize();
		
	}
	
	@Test
	public void start() throws Exception
	{
		//pagescreenshot -->TakesScreenshot
		
		File s12=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		
		FileHandler.copy(s12, new File("./Sshot/s123.png"));
		
		//Elemental screenshot -->getscreenshotas
		
		WebElement button=d.findElement(By.xpath("//div[@class='FPdoLc lJ9FBc']/center/input[2]"));
		
		File s14=button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s14, new File("./Sshot/s235.png"));
	}

}
