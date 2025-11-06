package sp12;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNggg {
	WebDriver d;
@BeforeSuite
public void abc1()
{
	System.out.println("Beforesuite");
	
}

@BeforeTest
public void abc2()
{
//	WebDriverManager.chromedriver().setup();
//	ChromeOptions c=new ChromeOptions();
//	c.addArguments("--remote-allow-origins=*");
//	d=new ChromeDriver(c);
	System.out.println("Beforetest");
	
}

@BeforeClass
public void abc3()
{
	System.out.println("Beforeclass");
}

@BeforeMethod
public void abc4()
{
//	d.get("https://www.google.com");
//	d.manage().window().maximize();
	System.out.println("Beforemethod");
}

@Test(dependsOnMethods = {"abc6"}, invocationCount = 2, groups= {"A"})
public void abc5()
{
	System.out.println("Test1");
}

@Test(priority=1, groups= {"B"})
public void aaa6()
{
	System.out.println("Test2");
}

@Test (groups= {"A"})
public void abc6()
{
	System.out.println("Test3");
}

@AfterMethod
public void abc7()
{
	System.out.println("Aftermethod");
}

@AfterClass
public void abc8()
{
	System.out.println("Afterclass");
}

@AfterTest
public void abc9()
{
	System.out.println("Aftertest");
}

@AfterSuite
public void abc10()
{
	System.out.println("Aftersuite");
}
}
