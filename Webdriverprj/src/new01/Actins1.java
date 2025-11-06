package new01;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

public class Actins1 {
	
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
		d.get("https://demoqa.com/text-box");
		d.manage().window().maximize();
	}
	
	@Test
	public void testing()
	{
		WebElement ele=d.findElement(By.id("draggable"));
		
		
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebDriverWait wt=new WebDriverWait(d,Duration.ofSeconds(20));
		wt.until(ExpectedConditions.elementToBeClickable(ele));
		
//		
//		d.findElement(By.id("droppableExample-tab-accept")).click();
//		WebElement acc=d.findElement(By.id("acceptable"));
//		WebElement tar=d.findElement(By.id("droppable"));
//		
//		Actions act=new Actions(d);
//	
//		act.dragAndDrop(acc, tar);
//		act.perform();
		
//	//	WebElement dbutton=d.findElement(By.id("doubleClickBtn"));
//		WebElement Rb=d.findElement(By.id("rightClickBtn"));
//		JavascriptExecutor  js=(JavascriptExecutor)d;
//		js.executeScript("window.scrollBy (0,500)"," ");
		WebElement f1=d.findElement(By.id("userName"));
		WebElement f2=d.findElement(By.id("userEmail"));
		f1.sendKeys("ABCD");
		Actions act=new Actions(d);
	//act.doubleClick(Rb);
//		act.contextClick(Rb);
		act.keyDown(f1,Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.keyDown(f1,Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL);
		act.keyDown(f2,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
		
	}

}
