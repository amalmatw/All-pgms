package pgms;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm10_screenshot
{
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
		d.get("https://grand.techfriar.xyz/");
		
	}

}
