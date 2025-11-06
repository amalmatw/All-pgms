package new01;

import java.io.File;
import java.io.IOException;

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

public class Screensht {

	WebDriver d;
	
	@Before
	public void start()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@Test
	public void testing() throws Exception
	{
		d.get("https://www.google.com");
		d.manage().window().maximize();
		
		//pagescreenshot
		
		File s1=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File("./Sshot/shot1.png"));
		
		//Element screenshot
		Thread.sleep(5000);
		WebElement b=d.findElement(By.xpath("//div[@class='FPdoLc lJ9FBc']/center/input[2]"));
		File s2=b.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s2, new File("./Sshot/shot2.png"));
	}

}
