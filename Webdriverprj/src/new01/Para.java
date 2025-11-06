package new01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Para {
WebDriver d;

@Parameters({"A"})
@BeforeTest
public void setup(String a)
{
	if(a.equalsIgnoreCase("chrome"))
	{
	WebDriverManager.chromedriver().setup();
	ChromeOptions c=new ChromeOptions();
	c.addArguments("--remote-allow-origins=*");
	d=new ChromeDriver(c);
	}
	else if(a.equalsIgnoreCase("edge"))
	{
		WebDriverManager.edgedriver().setup();
		EdgeOptions e=new EdgeOptions();
		e.addArguments("--remote-allow-origins=*");
		d=new EdgeDriver(e);
	}
}

@BeforeMethod
public void url()
{
	d.get("https://www.google.com");
	d.manage().window().maximize();
}


@Test
public void testing()
{
	String exp="Google";
	String act=d.getTitle();
	
	if(act.equals(exp))
	{
		System.out.println("Success");
	}
	else
	{
		System.out.println("Failed");
	}
}

@AfterMethod
public void ebaout()
{
	System.out.println("Hiii"); 
}

@AfterTest
public void finish()
{
	//d.close();
}

}
