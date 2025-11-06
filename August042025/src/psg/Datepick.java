package psg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Datepick {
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
		d.get("https://demo.automationtesting.in/Datepicker.html");
		d.manage().window().maximize();
	}
	
	@Test
	public void test01()
	{
//		d.findElement(By.id("datepicker1")).click();
//		
//		
//		
//		String req="February";
//		
//		while(true)
//		{
//			WebElement month=d.findElement(By.xpath("//div[@class='ui-datepicker-title']/span[1]"));
//			
//			String act=month.getText();
//			System.out.println(month.getText());
//		if(act.equalsIgnoreCase(req))
//		{
//			break;
//		}
//		else
//		{
//			d.findElement(By.xpath("//a[@data-handler='next']")).click();
//		
//		}
//		}
//		String reqdt="15";
//		
//		List<WebElement> dt=d.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td"));
//		
//		System.out.println(dt.size());
//		for(WebElement date:dt)
//		{
//			String actdt=date.getText();
//			
//			if(actdt.equals(reqdt))
//			{
//				date.click();
//			}
//		}
		
		String req="February";
		d.findElement(By.id("datepicker2")).click();
		WebElement mnth=d.findElement(By.xpath("//*[@title='Change the month']"));
		
		Select sl=new Select(mnth);
		
		List<WebElement> opt=sl.getOptions();
		
		System.out.println(opt.size());
		
		for(WebElement mnths:opt)
		{
			String act=mnths.getText();
			System.out.println(mnths.getText());
			
			if(act.equals(req))
			{
				mnths.click();
				break;
			}
}
}}