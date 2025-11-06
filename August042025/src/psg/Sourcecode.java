package psg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sourcecode {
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
	d.get("https://www.google.com");
	d.manage().window().maximize();
}

@Test
public void test1()
{
	String code=d.getPageSource();
	String exp="Store";
	
	if(code.contains(exp))
	{
		System.out.println("Found");
	}
}

@AfterTest
public void cl()
{
	d.close();
}

}
