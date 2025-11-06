package sp12;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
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
		
		d.get("https://www.google.com");
		d.manage().window().maximize();
		
		String exp="I'm Feeling Lucky";
		
		String act=d.getTitle();
		
//		if(exp.equals(act))
//		{
//			System.out.println("Title verified");
//		}
		
//		SoftAssert sa=new SoftAssert();
//		sa.assertEquals(exp,act);
		
//		String pg=d.getPageSource();
//		System.out.println(pg.contains(exp));
		
	//	d.findElement(By.name("q")).sendKeys("cars",Keys.ENTER);
		
		WebElement key=d.findElement(By.name("q"));
		key.sendKeys("Cars");
		key.submit();
		
		
	//	d.close();

	}

}
