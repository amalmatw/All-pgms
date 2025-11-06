package new01;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgmjuni {
	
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
	public void test()
	{
		d.get("https://www.google.co.in");
		d.manage().window().maximize();
		String title=d.getTitle();
		System.out.println("The title of the webpage: "+title);
		
		//d.findElement(By.name("q")).sendKeys("Poco f7 launch in india and specs",Keys.ENTER);
		
		WebElement b=d.findElement(By.name("q"));
		b.sendKeys("poco f7");
		b.submit();
		
}
	
//	@After
//	public void finish()
//	{
//		d.close();
//	}

}
