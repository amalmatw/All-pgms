package test01;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerthndl {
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
	d.get("https://demo.automationtesting.in/Alerts.html");
	d.manage().window().maximize();
}

@Test
public void test01() throws Exception
{
//	d.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
//	Alert a;
//	a=d.switchTo().alert();
//	//a.accept();
//	a.dismiss();
//	
//	d.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[2]")).click();
//	d.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
//	a=d.switchTo().alert();
//	System.out.println(a.getText());
//	//a.accept();
//	a.dismiss();
	
	d.findElement(By.xpath("//ul[@class='nav nav-tabs nav-stacked']/li[3]")).click();
	WebElement button=d.findElement(By.xpath("//button[@onclick='promptbox()']"));
	button.click();
	Alert a=d.switchTo().alert();
	a.sendKeys("Tom harris");
	a.accept();
	File s2c=button.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s2c, new File("./Screenshot/s2.png"));
	File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(src, new File("./Screenshot/S1.png"));
	
	
}
}
