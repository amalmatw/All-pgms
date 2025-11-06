package new01;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dsp {
	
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
		d.get("https://stage.danti.techfriar.xyz/");
		d.manage().window().maximize();
		
		WebElement logo=d.findElement(By.xpath("//div[@class='header_logo__iEihy']/a/img[1]"));
		
		System.out.println(logo.isDisplayed());
		
		WebElement button=d.findElement(By.xpath("//div[@class='appButton header_secondaryButton__viOe4']/button"));
		
		System.out.println(button.isEnabled());
		
		button.click();
		Thread.sleep(5000);
	
		d.findElement(By.xpath("//*[@id='recaptcha-anchor']/div[1]")).click();
		
		
	}
	

}
