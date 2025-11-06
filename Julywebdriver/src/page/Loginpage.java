package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Loginpage {
	
	WebDriver d;
	By id=By.name("email");
	By pass=By.name("password");
	By submit=By.xpath("//*[@type='button']");
	
	
	public Loginpage(WebDriver d)
	{
		this.d=d;
	}
	
	public void lop(String user,String passe)
	{
		d.findElement(id).sendKeys(user);
		d.findElement(pass).sendKeys(passe);
		d.findElement(submit).click();
//		List<WebElement> dts=d.findElements(By.xpath("//div[@class='uitk-month uitk-month-double uitk-month-double-right']/table/tbody/tr/td"));
//		
//		for(WebElement dt:dts)
//		{
//			String exp="15";
//			String act=dt.getText();
//			if(act.equals(exp))
//			{
//				dt.click();
//			}
			
//		}
	}
			

}
