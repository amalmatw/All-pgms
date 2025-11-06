package psg;

import java.io.File;
import java.io.IOException;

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

public class Scrnshot {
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
	d.get("https://test.danti.techfriar.xyz/login");
	d.manage().window().maximize();
}

@Test
public void test01() throws Exception
{
	//page screenshot
	
	File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(src, new File("./Screenshot/s1.png"));
	
	//Element screenshot
	WebElement button=d.findElement(By.xpath("//button[@type='button']"));
	File sc=button.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(sc, new File("./Screenshot/s2.png"));
	
}
}
