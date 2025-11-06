package pgms;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Pgm09 {
	
	WebDriver d;
	
	@Before
	public void setup() {
		WebDriverManager.edgedriver().setup();
		d=new EdgeDriver();
	}
	
	@Test
	public void testing() throws InterruptedException
	{
		d.get("https://grand.techfriar.xyz/");
		d.manage().window().maximize();
		d.findElement(By.id("emailID")).sendKeys("molly@123.com");
		d.findElement(By.id("passwordID")).sendKeys("Admin123,.");
		d.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/div[2]/div/div[2]/div[4]/button/span")).click();
		Thread.sleep(7000);
		//suggestion
	/*	d.findElement(By.xpath("//div[@class='sidebar_sidebarMenuTop__jj_4p']/nav/li[4]/a[1]")).click();
		//d.findElement(By.xpath("//*[@id=\"__next\"]/div[2]/div/aside/div[2]/div[1]/nav/li[4]/a")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//h1[contains(text(),'Suggestions')]/span/button")).click();
		Thread.sleep(5000);
		d.findElement(By.xpath("//span[contains(text(),'Send suggestion')]")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//input[@id='Suggestion']")).sendKeys("Pls do it my friend");
		d.findElement(By.xpath("//div[@class='ant-select-selector']/span[1]")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//div[@aria-selected='false']/div/div/div[2]/span/span[contains(text(),'Rahul Venugopal')]")).click();
		//d.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/div[2]/div/div/div[1]/div[1]/div/div[3]/div/div/div[2]/div/div/div/div[2]/div[1]/div/div/div[1]/div/div/div[2]/span/span")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//textarea[@id='SuggestionComment']")).sendKeys("Its been several times i have been informing reagrding the issue");
		d.findElement(By.xpath("//span[contains(text(),'Send suggestion')]")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//div[@class='ant-modal-content']/div[2]/button")).click(); */
		//task
		d.findElement(By.xpath("//div[@class='sidebar_sidebarMenuTop__jj_4p']/nav/li[2]/a[1]")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//h1[contains(text(),'Tasks')]/span/button[1]")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//span[contains(text(),'General')]")).click();
		d.findElement(By.xpath("//input[@id='TaskName']")).sendKeys("Task Hahaha");
		Thread.sleep(7000);
		WebElement c= d.findElement(By.id("AddGuests"));
		Thread.sleep(7000);
				c.sendKeys("Monty");
				Thread.sleep(7000);
				d.findElement(By.xpath("//span[contains(text(),'Monty')]")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//div[@class='ant-select-selector']/div")).click();
		Thread.sleep(7000);
		d.findElement(By.xpath("//div[@class='rc-virtual-list-holder-inner']/div[2]/div")).click();
	//	d.findElement(By.xpath("/html/body/div[5]/div/div/div/div/div[3]/div[1]/div/div/div[2]/div/div/div[2]/span")).click();
		//d.findElement(By.xpath("//*[@id=\"taskTypeId\"]/div/div[8]/div/div/div/div/div")).sendKeys("tony");
		
	//	Thread.sleep(7000);
	//	d.findElement(By.xpath("//span[contains(text(),'Monty')]")).click();
		//Thread.sleep(7000);
	//	d.findElement(By.id("AddTaskMembers")).sendKeys("rocky",Keys.ENTER);
	//	Thread.sleep(5000);
		//d.findElement(By.id("AddTaskMembers")).sendKeys("monty",Keys.ENTER);
		//d.findElement(By.xpath("//div[@class='ant-select-selector']/div")).click();
		//Thread.sleep(7000);
	//	d.findElement(By.xpath("/html/body/div[17]/div/div/div/div/div[3]/div[1]/div/div/div/div/div/div[2]/span")).click();
		//d.findElement(By.xpath("//span[contains(text(),'rocky')]")).click();
		
		
		}
	
//	@After
//	public void finish()
//	{
//		d.close();
//	}

}
