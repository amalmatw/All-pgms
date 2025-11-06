package PageClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utility.Excelhandler;

public class Dantilogin {
	
	WebDriver d;
	//Login page
	By mail=By.name("Login ID");
	By Nextbutton=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div[2]/div[2]/button");
	By password=By.name("password");
	By Loginbutton=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div[3]/button");
	By otp1=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/div[1]/div[2]/div/div/input[1]");
	By otp2=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/div[1]/div[2]/div/div/input[2]");
	By otp3=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/div[1]/div[2]/div/div/input[3]");
	By otp4=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/div[1]/div[2]/div/div/input[4]");
	By Confirmbutton=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/button");
	
	public Dantilogin(WebDriver d)
	{
		this.d=d;
	}
	
	public void Login()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		String path="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\login.xlsx";
		String sheet="Sheet1";
		
		int lstcount=Excelhandler.lcount(path, sheet);
		
		for (int i=1;i<=lstcount;i++)
		{
			
			String user=Excelhandler.values(path,sheet,i,0);
			String pass=Excelhandler.values(path, sheet, i, 1);
			//dn.Login(user, pass);
			d.findElement(mail).clear();
			d.findElement(mail).sendKeys(user);
			d.findElement(Nextbutton).click();
			d.findElement(password).sendKeys(pass);
			d.findElement(Loginbutton).click();
			
		}
		
		
	}
	
	public void Otpv()
	{   d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		d.findElement(otp1).sendKeys("1");
		d.findElement(otp2).sendKeys("2");
		d.findElement(otp3).sendKeys("3");
		d.findElement(otp4).sendKeys("4");
		d.findElement(Confirmbutton).click();
	}
	}
	


