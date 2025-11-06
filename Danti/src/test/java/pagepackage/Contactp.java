package pagepackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;


public class Contactp {
    WebDriver d;
	By contacticon=By.xpath("//div[@class='sidebar_sidebarMenuTop__VGH7q']/nav/li[6]/div/a");
	By addbutton=By.xpath("//span[@class='contactHeader_addGreenIcon__VL1FZ']");
	By firstname=By.name("firstName");
	By Lasttname=By.name("lastName");
	By phonenum=By.xpath("//input[@type='tel']");
	By countrycode=By.xpath("//div[@class='selected-flag']");
	By codeoption=By.xpath("//ul[@class='country-list']/li[5]");
	By mailaddress=By.name("emailAddress");
	By company=By.id("AddCompany");
	By jobtitle=By.id("AddJobTitle");
	By compop1=By.xpath("//div[@class='rc-virtual-list']/div/div/div/div[1]");
	By jobopt=By.xpath("//div[contains(text(),'test mangaer')]");
	By savebutton=By.xpath("//*[contains(text(),'Save contact')]");
	
	public Contactp(WebDriver d)
	{
		this.d=d;
	}
	
	

	public void addcontactsp(String firstname2, String lastname, String mob, String email)
	{
		// TODO Auto-generated method stub
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		d.findElement(contacticon).click();
		d.findElement(addbutton).click();
		d.findElement(firstname).sendKeys(firstname2);
		d.findElement(Lasttname).sendKeys(lastname);
		d.findElement(phonenum).sendKeys(mob);
		d.findElement(mailaddress).sendKeys(email);
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,1000)",0);
				
		d.findElement(company).click();
		d.findElement(compop1).click();
		d.findElement(jobtitle).click();
		d.findElement(jobopt).click();
	//	d.findElement(savebutton).click();
		
	}
	
}
