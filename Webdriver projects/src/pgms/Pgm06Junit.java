package pgms;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm06Junit {

	WebDriver d;
	
	@Before
	
	public void setup()
	{
		WebDriverManager.edgedriver().setup();
		d=new EdgeDriver();
	}
	
	@Test
	
	public void test()
	{
		d.get("https://www.google.com");
		
		System.out.println(d.getTitle());
		
	}
	
	@After
	
	public void finish()
	{
		d.close();
	}
}
