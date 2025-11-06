package test01;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Drop {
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
		d.get("https://register.rediff.com/register/register.php?FormName=user_details");
		d.manage().window().maximize();
	}
	
	@Test
	public void test()
	{
		WebElement date= d.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
		WebElement Month= d.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
		WebElement year= d.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
		
	//	val.click();
	//	d.findElement(By.xpath("//[Contains(@class,' css-2613qy')]/div[2]")).click();
		
//		Select ss=new Select(val);
//		
//		ss.selectByVisibleText("Group 1, option 1");
		
		Select ss=new Select(date);
		
		ss.selectByValue("06");
		
		List<WebElement> cc=ss.getOptions();
		
		System.out.println(cc.size());
		
		for(WebElement ff:cc)
		{
			System.out.println(ff.getText());
		}
		
//		Select s1=new Select(Month);
//		
//		ss.selectByVisibleText("MAR");
//		
//		Select s2=new Select(year);
//		
//		s2.selectByIndex(2010);
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
//		WebDriverWait w=new WebDriverWait(d,Duration.ofSeconds(50));
//		w.until(ExpectedConditions.elementSelectionStateToBe(null, false));
	}
	

}


