package test01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Titlever {

	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver d;
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
		
		d.get("https://www.google.com");
		d.manage().window().maximize();
		
		String exp="Google";
		
		String act=d.getTitle();
		
		String pg=d.getPageSource();
		
		
		
		if(exp.equals(act))
		{
			System.out.println("Title verified");
		}
		
		if(pg.contains("I'm Feeling Lucky"))
		{
			System.out.println("Exists");
		}
		
		d.close();
	}

}
