package pckg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.v108.runtime.model.WebDriverValue.Type;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Multipletabsh {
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
		d.get("https://www.demo.guru99.com/popup.php");
		d.manage().window().maximize();
	}
	
	@Test
	public void start()
	{
		
		
		String current=d.getWindowHandle();
		//System.out.println(current);
		d.findElement(By.xpath("//*[contains(text(),'Click Here')]")).click();
		Set<String> hls=d.getWindowHandles();
		
		for(String f:hls)
		{
			if(!f.equals(current))
			{
				d.switchTo().window(f);
			
				d.findElement(By.name("emailid")).sendKeys("abc@email.com");
				d.findElement(By.name("btnLogin")).click();
				WebDriver d1=d.switchTo().newWindow(WindowType.TAB);
				d1.get("https://www.facebook.com");
				d.switchTo().window(current);
				//d.close();
				//d.quit();
			}
			
			d.switchTo().window(current);
			
		}
		
	}


}
