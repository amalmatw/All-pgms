package pageclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;

public class Home 
{
	WebDriver d;
	
	By button4=By.xpath("//span[contains(text(),'Go to my account') ]");
	By button5=By.xpath("//nav[@class='Navbar']/div[1]/div[2]/div[1]");
	By setting=By.xpath("/html/body/div[2]/div/div/ul/li[1]");
	By ps=By.xpath("//*[@id=\"__next\"]/div/div/div[1]/div[1]/div/span");
	
	By vmail=By.xpath("//span[contains(text(),'Verify E-mail ID')]");
	By O1=By.xpath("//input[@aria-label='Please enter OTP character 1']");
	By O2=By.xpath("//input[@aria-label='Please enter OTP character 2']");
	By O3=By.xpath("//input[@aria-label='Please enter OTP character 3']");
	By O4=By.xpath("//input[@aria-label='Please enter OTP character 4']");
	By button6=By.xpath("//div[@class='emailSettingsView_btn__HurSf']/button");
	
	By phno=By.xpath("//input[@type='tel']");
	By title=By.name("designation");
	By street=By.name("street");
	By state=By.name("state");
	By location=By.name("location");
	By city=By.name("city");
	By country=By.xpath("//*[@id=\"__next\"]/div/div/div[1]/div[2]/div/div[1]/div/div[3]/div/div/div[4]/div/div/div");
	By con=	By.xpath("//div[@class='rc-virtual-list-holder-inner']/div[6]");

	By zip=By.name("zip");
	By bio=By.name("shortBio");
	By button7=By.xpath("//span[contains(text(),'Save changes')]");
	
	By freeb=By.cssSelector(".ant-col:nth-child(2) .card_price .ant-btn > span");
	By N=By.cssSelector(".mainPage_modalDecisionBtn__KCs7D > button:nth-child(1)");
	By Y=By.xpath("//button[contains(text(),'Yes')]");
	By uid=By.xpath("/html/body/div[3]/div/div[2]/div/div[2]/div/center/div/div[1]/div/button");
	By passid=By.xpath("/html/body/div[3]/div/div[2]/div/div[2]/div/center/div/div[2]/div/button");
	By em=By.name("emailID");
	
	By activate=By.xpath("//div[@class='ant-row css-htwhyh']/div[2]/center/a/button");
	By country1=By.xpath("//*[@id=\"__next\"]/div[1]/div/div[2]/form/div[3]/div[4]/div/div/div/div[1]");
	By con2=By.xpath("//div[@class='rc-virtual-list-holder-inner']/div[6]");
	By card=By.name("cardnumber");
	By exp=By.name("exp-date");
	By button8=By.xpath("//button[contains(text(),'Submit')]");
	By close=By.xpath("//body/div[2]/div[1]/div[2]/div[1]/div[2]/button[1]");
	
	By bill=By.xpath("/html/body/div[2]/div/div/ul/li[2]");
	By carddt=By.xpath("//span[contains(text(),'Add card details')]");
	By name2=By.name("cardname");
	By cardnum=By.name("cardNumber");
	By carddte=By.name("mmyy");
	By button9=By.xpath("/html/body/div[5]/div/div[2]/div/div[2]/div/div[2]/button");
	
	By cntct=By.xpath("//a[@href='/contact']");
	By asst=By.xpath("//span[@class='ant-select-selection-item']");
	By op1=By.xpath("//div[@class='rc-virtual-list-holder-inner']/div[1]");
	By cmnt=By.id("commnt");
	public Home(WebDriver d)
	{
		this.d=d;
	}
	
	public void window()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		d.manage().window();
		d.findElement(button4).click();
	}
	public void settings()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		d.findElement(button5).click();
		d.findElement(setting).click();
		d.findElement(ps).click();
		d.findElement(phno).sendKeys("9855622");
		d.findElement(title).sendKeys("Boss");
		d.findElement(street).sendKeys("MG Road");
		d.findElement(state).sendKeys("Kerala");
		d.findElement(location).sendKeys("Mundamveli");
		d.findElement(city).sendKeys("Kochi");
		d.findElement(country).click();
		d.findElement(con).click();
		d.findElement(zip).sendKeys("866552");
		d.findElement(bio).sendKeys("Hey there");
		d.findElement(button7).click();
		
		
		
	
	
	}
	public void mailverification()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		d.findElement(button5).click();
		d.findElement(setting).click();
		d.findElement(ps).click();
		d.findElement(vmail).click();
		d.findElement(O1).sendKeys("1");
		d.findElement(O2).sendKeys("2");
		d.findElement(O3).sendKeys("3");
		d.findElement(O4).sendKeys("4");
		d.findElement(button6).click();
	}
	
	public void freetrail()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		d.findElement(freeb).click();
		//JavascriptExecutor js= (JavascriptExecutor)d;
		//js.executeScript("arguments[0].click();",d.findElement(N));
		//d.findElement(N).click();
		d.findElement(Y).click();
	//	d.findElement(uid).click();
		
		d.switchTo().newWindow(WindowType.WINDOW);
		d.get("https://qa.app.untask.techfriar.xyz/");
		WebElement e=d.findElement(em);
		Actions act=new Actions(d);
		act.keyDown(e, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		
		act.perform();
		
	}
	
	public void activate() 
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		d.findElement(activate).click();
		
		d.findElement(country1).click();
		d.findElement(con2).click();
		JavascriptExecutor js= (JavascriptExecutor)d;
		
		
		//d.findElement(card).click();
		//d.findElement(card).sendKeys("4242 4242 4242 4242");
	//	d.findElement(exp).sendKeys("04 / 25");
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		d.findElement(button8).click();
		d.findElement(close).click();
	}
	public void paymentmethod()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		d.findElement(button5).click();
		d.findElement(bill).click();
		d.findElement(carddt).click();
		d.findElement(name2).clear();
		d.findElement(name2).sendKeys("Jobin");
		d.findElement(cardnum).clear();
		d.findElement(cardnum).sendKeys("4242 4242 4242 4242");
		d.findElement(carddte).clear();
		d.findElement(carddte).sendKeys("1125");
		d.findElement(button9).click(); //not working
		
		
	}
	
	public void contactus()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		d.findElement(button5).click();
		d.findElement(cntct).click();
		d.findElement(asst).click();
		d.findElement(op1).click();
		d.findElement(cmnt).sendKeys("Okay Okay OKay");
	}

}

