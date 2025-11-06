package pagepackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Assetgeneral 
{
	WebDriver d;
	By Asseticon =By.xpath("//div[@class='appLayout_sidebarWrapper__qtTeH']/aside/div[2]/div/nav/li[2]");
	
	public void Assetgeneral(WebDriver d)
	{
		this.d=d;
	}
	
	public void assetGe()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(45));
		d.findElement(Asseticon).click();
	}
	

}
