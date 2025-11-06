package test01;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Screenshottest {
	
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
   public void testing() throws Exception
   {
	   d.get("https://www.google.com");
	   
//	   File s=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
//	   
//	//   FileHandler.copy(s, new File("C:\\automation\\sshot.png"));
//	   
//	   FileHandler.copy(s,new File("./Sfolder/a123.png"));

	   WebElement t=d.findElement(By.xpath("/html/body/div[1]/div[3]/form/div[1]/div[1]/div[4]/center/input[1]"));
	   File r=t.getScreenshotAs(OutputType.FILE);
	   FileHandler.copy(r, new File("./Sfolder/button.png"));
	   
   }
}
