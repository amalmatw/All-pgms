package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Page01 {
	
	WebDriver d;
	@FindBy(name ="email")
	WebElement userid;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//button[@type='button']")
	WebElement button;
		
		
	
	
	public Page01(WebDriver d)
	{
		this.d=d;
		PageFactory.initElements(d, this);
	}
	
	public void signup(String user,String pass)
	{
		userid.sendKeys(user);
		password.sendKeys(pass);
		button.click();
	}
	
	

}
