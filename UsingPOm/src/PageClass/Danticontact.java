package PageClass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import Utility.Excelhandler;

public class Danticontact {
	
	WebDriver d;
	String fname;

	By contacticon=By.xpath("//div[@class='sidebar_sidebarMenuTop__VGH7q']/nav/li[6]/div/a");
	By addbutton=By.xpath("//span[@class='contactHeader_addGreenIcon__VL1FZ']");
	By firstname=By.name("firstName");
	By Lasttname=By.name("lastName");
	By phonenum=By.xpath("//input[@type='tel']");
	By countrycode=By.xpath("//*[@id=\"__next\"]/div/main/div/div[2]/div/div[2]/div/div/div/div[3]/div/div[2]/div/div");
	
	
	public Danticontact(WebDriver d)
	{
		this.d=d;
	}
	
	public void contacts() throws IOException
	{
		Excelhandler ex=new Excelhandler();
		
		d.findElement(contacticon).click();
		d.findElement(addbutton).click();
		d.findElement(firstname).sendKeys();
		d.findElement(Lasttname).sendKeys(null);
		d.findElement(phonenum).sendKeys(null);
		Select sel=new Select(d.findElement(countrycode));
		sel.selectByVisibleText(null);
		
		
	}
	
}
