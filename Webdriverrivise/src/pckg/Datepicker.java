package pckg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Datepicker {
	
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
		d.get("https://www.expedia.co.in/?locale=en_GB&siteid=27&semcid=IN.B.GOOGLE.BT-c-EN.GT&semdtl=a118255096863.b1141899702539.g1kwd-12670071.e1c.m1CjwKCAiA5eC9BhAuEiwA3CKwQqzIH8tpu0-EjouY5-V2KaB8n9Ik7fl--xkhM4GdVed3hPIiYvNmHxoCSRoQAvD_BwE.r1ea9bcdebce2815402ebf2bd02353ca917be42750b1f2cc8ae52a2db6b718f2f9.c1SD6l1kQU6GVkRdQbNOryMA.j19149269.k1.d1624927912422.h1e.i1.l1.n1.o1.p1.q1.s1.t1.x1.f1.u1.v1.w1&gad_source=1&gclid=CjwKCAiA5eC9BhAuEiwA3CKwQqzIH8tpu0-EjouY5-V2KaB8n9Ik7fl--xkhM4GdVed3hPIiYvNmHxoCSRoQAvD_BwE");
		d.manage().window().maximize();
	}
	
	@Test
	public void begin()
	{
		d.findElement(By.name("EGDSDateRange-date-selector-trigger")).click();
		
		
		while(true)
		{
			String exp="November 2025";
			String act=d.findElement(By.xpath("//*[@class='uitk-month uitk-month-double uitk-month-double-left']/span[1]")).getText();
		if(act.equalsIgnoreCase(exp))
		{
			System.out.println("Success");
			List<WebElement> dt=d.findElements(By.xpath("//div[@class='uitk-month uitk-month-double uitk-month-double-left']/table/tbody/tr/td"));
			
			for(WebElement date:dt)
			{
				
				String actdt=date.getText();
				System.out.println(actdt);
				
					if(actdt.equals("15"))
					{
						date.click();
						
					}
					if(actdt.equals("6"))
					{
						date.click();
					}
				
				
			} break;
			
		}
		else
		{
			d.findElement(By.xpath("//*[@class='uitk-cal-controls']/div[2]")).click();
		}
	}
	}

}
