package pckg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amazon {
	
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
		d.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=18234125286251035329&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9149273&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		d.manage().window().maximize();
//		d.findElement(By.xpath("//div[@id='nav-xshop-container']/div/a[7]")).click();
//		d.findElement(By.id("nav-cart")).click();
//		d.findElement(By.xpath("//div[@id='nav-tools']/a[2]")).click();
//		Thread.sleep(3000);
//		d.findElement(By.id("ap_email_login")).sendKeys("abc@email.com");
//		d.findElement(By.xpath("//input[@type='submit']")).click();
//		
//		d.navigate().back();
//		d.findElement(By.id("nav-hamburger-menu")).click();
		
		List<WebElement> l=d.findElements(By.tagName("a"));
		System.out.println(l.size());
		for(WebElement r:l)
		{
		System.out.println(r);
			//System.out.println(r.getText() +"---->"+r.getAttribute("href"));
			
		}
	
		
	}
	
	@After
	public void finish()
	{
		d.close();
	}
	

}
