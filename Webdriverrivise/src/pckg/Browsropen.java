package pckg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Browsropen {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\automation\\eclipse\\Chromedriver 133\\chromedriver-win32\\chromedriver-win32\\chromedriver.exe");
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		ChromeDriver d=new ChromeDriver(c);
		d.get("https://www.google.co.in/");
		System.out.println(d.getTitle());
		System.out.println("******************************************");
		String a=d.getPageSource();
		//System.out.println(a);
//		Thread.sleep(3000);
//		d.close();
		boolean b=a.contains("Feeling");
		System.out.println(b);

	}

}
