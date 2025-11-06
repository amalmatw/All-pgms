package pageclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dashpage {
	
		WebDriver d;
		By ga=By.xpath("//*[contains(text(),'Go to my account')]");
		
		
		public Dashpage(WebDriver d)
		{
			this.d=d;
		}
		
		public void firstwindow()
		{
			String pop=d.getWindowHandle();
			d.switchTo().window(pop);
			d.findElement(ga).click();
		}
}
