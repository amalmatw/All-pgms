package new01;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Actins {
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
//		d.get("https://www.ebay.com");
//		d.get("https://register.rediff.com/register/register.php?FormName=user_details");
		d.get("https://demo.guru99.com/test/simple_context_menu.html");
		d.manage().window().maximize();
		
	
		
	}
	
	@Test
	public void test() throws Exception
	{
//	WebElement a=d.findElement(By.xpath("//div[@id='vl-flyout-nav']/ul/li[3]"));
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		Actions act=new Actions(d);
//		act.moveToElement(a);
//		act.perform();
//		Thread.sleep(5000);
//		d.findElement(By.xpath("//a[contains(text(),'Apple')]")).click();
		
//		WebElement b=d.findElement(By.xpath("//div[@class='form-section']/div[2]/input"));
//		b.sendKeys("Tom");
//		WebElement target=d.findElement(By.xpath("//div[@class='form-section']/div[3]/div/input"));
//		
//		act.keyDown(b, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
//		act.keyDown(b,Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL);
//		act.keyDown(target, Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL);
//		act.perform();
		
//		WebElement r=d.findElement(By.xpath("//*[contains(text(),'right click me')]"));
//		act.contextClick(r);
//		act.perform();
		WebElement u=d.findElement(By.xpath("//*[contains(text(),'Double-Click Me To See Alert')]"));
		act.doubleClick(u);
		
		act.perform();
		
		WebDriverWait w=new WebDriverWait(d,Duration.ofSeconds(30));
		w.until(ExpectedConditions.visibilityOfElementLocated(null));
		d.navigate().back();
		d.navigate().forward();
		d.navigate().refresh();
		d.navigate().to("");
		
	}
}
