package testscripts;

import org.openqa.selenium.chrome.ChromeDriver;

public class Pgm01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("Webdriver.chrome.driver", "C:\\automation\\eclipse\\Chromedriver\\chromedriver.exe");
		ChromeDriver d=new ChromeDriver();
		d.get("https://www.google.com");

	}

}
