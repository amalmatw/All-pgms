package new01;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dtadrivn {
	WebDriver d;
	
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void Url()
	{
		d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test
	public void testing() throws Exception
	{
		
		
		File f=new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\deals.xlsx");
		
		FileInputStream f1=new FileInputStream(f);
		
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		
		XSSFSheet sh=wb.getSheet("Sheet1");
		
		int lst=sh.getLastRowNum();
		
		for(int i=1; i<=lst; i++)
		{
			
			String user=sh.getRow(i).getCell(1).getStringCellValue();
			String pass=sh.getRow(i).getCell(2).getStringCellValue();
			
			WebElement userid=d.findElement(By.xpath("//div[@class='float-label_floatLabel__hDQlE undefined']/input[1]"));
			WebElement password=d.findElement(By.name("password"));
			WebElement Sbutton=d.findElement(By.xpath("//button[@type='button']"));
			Actions act=new Actions(d);
			act.keyDown(userid, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
			act.keyDown(Keys.DELETE).keyUp(Keys.DELETE);
			
			
			act.keyDown(password, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
			act.keyDown(Keys.DELETE).keyUp(Keys.DELETE);
			
			act.perform();
			userid.sendKeys(user);
			password.sendKeys(pass);
			Sbutton.click();
			
			
			}
//		WebElement otp1=d.findElement(By.xpath("//div[@class='app-otp-field_otpInputStyle__YEl1h']/input[1]"));
//		WebDriverWait wt=new WebDriverWait(d,Duration.ofSeconds(30));
//		wt.until(ExpectedConditions.visibilityOf(otp1));
//		Thread.sleep(3000);
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		d.findElement(By.xpath("//div[@class='app-otp-field_otpInputStyle__YEl1h']/input[1]")).sendKeys("1");
		d.findElement(By.xpath("//div[@class='app-otp-field_otpInputStyle__YEl1h']/input[2]")).sendKeys("2");
		d.findElement(By.xpath("//div[@class='app-otp-field_otpInputStyle__YEl1h']/input[3]")).sendKeys("3");
		d.findElement(By.xpath("//div[@class='app-otp-field_otpInputStyle__YEl1h']/input[4]")).sendKeys("4");
		d.findElement(By.xpath("//div[@class='views_loginFormInner__EKbuY']/button")).click();
		
	//	d.navigate().refresh();
		d.findElement(By.xpath("//div[@class='ant-row views_cardGap__PkY_G css-1ie1wtd']/div[5]")).click();
	//	d.navigate().refresh();
		d.navigate().back();
		d.navigate().forward();
		d.navigate().to("https://www.google.com");
		
		
	}

}
