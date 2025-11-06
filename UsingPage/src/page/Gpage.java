package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Gpage {

	WebDriver d;
	
	By fieldid=By.id("loginId");
	By nextbutton=By.xpath("//*[@type='button']");
	By passfield=By.xpath("//input[@id='password']");
	By logbutton=By.xpath("//*[@type='button']");
	By otp1=By.xpath("//*[@class='otpInutField_otpContainer__ld_e7']//div/input[1]");
	By otp2=By.xpath("//*[@class='otpInutField_otpContainer__ld_e7']//div/input[2]");
	By otp3=By.xpath("//*[@class='otpInutField_otpContainer__ld_e7']//div/input[3]");
	By otp4=By.xpath("//*[@class='otpInutField_otpContainer__ld_e7']//div/input[4]");
	By subbutton=By.xpath("//*[@type='button']");
	
	
	public Gpage(WebDriver d)
	{
		this.d=d;
	}
	
	public void logpage(String id, String pass, int n1, int n2, int n3, int n4)
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		d.findElement(fieldid).sendKeys(id);
		d.findElement(nextbutton).click();
		d.findElement(passfield).sendKeys(pass);
		d.findElement(logbutton).click();
		d.findElement(otp1).sendKeys("1");
		d.findElement(otp2).sendKeys("2");
		d.findElement(otp3).sendKeys("3");
		d.findElement(otp4).sendKeys("4");
		d.findElement(subbutton).click();
	}
	

	
}
