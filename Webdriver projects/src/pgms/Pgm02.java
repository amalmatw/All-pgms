package pgms;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm02 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.edgedriver().setup();
	EdgeDriver d=new EdgeDriver();
		d.get("https://grand.techfriar.xyz/");
		d.manage().window().maximize();
		d.findElement(By.id("emailID")).sendKeys("molly@123.com");
		d.findElement(By.id("passwordID")).sendKeys("Admin123,.");
		d.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/div[2]/div/div[2]/div[4]/button/span")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/main/div/div[1]/div[1]/div[2]/div/div/div/button/span")).click();
//		Thread.sleep(5000);
//		d.findElement(By.xpath("/html/body/div[3]/div/div/ul/li/span/div")).click();
		d.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/div/aside/div[2]/div[2]/div/div/span")).click();
		d.findElement(By.xpath("/html/body/div[6]/div/div/ul/li[2]/span/a")).click();
		d.close();
		
	}

}
