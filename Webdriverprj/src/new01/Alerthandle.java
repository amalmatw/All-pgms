package new01;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerthandle {
	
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
	public void testing()
	{
		d.get("https://demoqa.com/alerts");
		d.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,500)"," ");
		d.findElement(By.id("promtButton")).click();
		//d.switchTo().alert().accept();
		Alert a=d.switchTo().alert();
		System.out.println(a.getText());
		a.sendKeys("Hello");
		a.accept();
	//	a.dismiss();
		
		
		
	}

}
