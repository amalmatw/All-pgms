package pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Prgm01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\automation\\eclipse\\Chrome driver 111\\chromedriver_win32\\chromedriver.exe");
		ChromeDriver d=new ChromeDriver();
		d.get("https://www.google.com");
		

	}

}
