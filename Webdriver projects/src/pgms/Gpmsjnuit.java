package pgms;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Gpmsjnuit {
	
	WebDriver d;
	
	@Test
	public void load()
	{ 
		
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-orgins=*");
		
		d=new ChromeDriver(c);
		d.get("https://www.google.com");
		
		
	}
	//
//	@After
//	public void close()
//	{
//		d.close();
//	}

}
