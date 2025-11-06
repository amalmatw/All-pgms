package psg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Titlever {

	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver d; 
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
		
		String Exp="Google";
		
		d.get("https://www.google.com");
		d.manage().window().maximize();
		String act=d.getTitle();
		
//		if(Exp.equals(act))
//		{
//			System.out.println("verified");
//		}
		Assert.assertEquals(act, Exp);
		
//		SoftAssert sa=new SoftAssert();
//		sa.assertEquals(Exp, act);
//		sa.assertAll();
		
		d.close();

	}

}
