package pgms;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm08 {
	WebDriver d;
	@Before
	public void setup()
	{
		WebDriverManager.edgedriver().setup();
		d=new EdgeDriver();
	}
	
	@Test
	public void test()
	{
		d.get("https://www.amazon.in");
		d.manage().window().maximize();
//		d.findElement(By.id("twotabsearchtextbox")).sendKeys("mobiles");
//		d.findElement(By.id("nav-search-submit-button")).click();
//		d.navigate().back();
//		d.findElement(By.xpath("//*[@id=\"nav-xshop\"]/a[7]")).click();
//		d.navigate().back();
//		d.findElement(By.xpath("//*[@id=\"nav-cart\"]")).click();
//		d.findElement(By.xpath("//*[@id=\"nav-link-accountList\"]")).click();
//		d.findElement(By.id("ap_email")).sendKeys("abc@gmail.com");
//		d.findElement(By.xpath("//*[@id=\"continue\"]")).click();
//		d.navigate().back(); d.navigate().back();
//		d.findElement(By.xpath("//*[@id=\"nav-hamburger-menu\"]/i")).click();
//		d.findElement(By.xpath("//*[@id=\"hmenu-content\"]/ul[1]/li[3]/a[contains(text(),'New Releases')]")).click();
//		
		List<WebElement> s=d.findElements(By.tagName("a"));
		List<WebElement> t=d.findElements(By.tagName("img"));
		System.out.println("Link count" + s.size());
		System.out.println(" Image count" + t.size());
		
//		for(WebElement r:s)
//		{
//			System.out.println(r.getText()+" -----"+r.getAttribute("href"));
//		}
		
		for(int i=0; i<t.size();i++)
		{
			WebElement f=t.get(i);
			System.out.println(f.getAttribute("class"));
		}
		
//		d.get("https://www.google.in");
//		d.manage().window().maximize();
//		//d.findElement(By.name("q")).sendKeys("football",Keys.ENTER);
//		WebElement x= d.findElement(By.name("q"));
//		x.sendKeys("cars");
//		x.submit();
		//d.findElement(By.name("btnK")).click();
	}
	
	@After
	public void close() throws InterruptedException
	{
		Thread.sleep(7000);
		d.close();
	}
	
}
