package new01;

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
	public void test() throws Exception
	{
		d.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=14909449443011833266&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9040212&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		d.manage().window().maximize();
		
		d.findElement(By.xpath("//div[@id='nav-xshop']/ul/li[12]")).click();
		d.findElement(By.id("nav-cart")).click();
		d.findElement(By.xpath("//div[@id='nav-link-accountList']/a[1]")).click();
		d.findElement(By.name("email")).sendKeys("abc@email.com");
		d.findElement(By.id("continue")).click();
		d.navigate().back();
		d.navigate().back();
		d.findElement(By.id("nav-hamburger-menu")).click();
		
		WebElement x=d.findElement(By.xpath("//*[contains(text(),'Computers & Accessories')]"));
		String y=x.getText();
		System.out.println(y);
		
		List<WebElement> l=d.findElements(By.tagName("a"));
		
		System.out.println(l.size());
		
		for(WebElement m:l)
		{
			System.out.println(m.getText()+"--->"+m.getAttribute("href"));
		}
		
		
		
				
		
		
	}
	
	@After
	public void end()
	{
		d.close();
	}
	
}
