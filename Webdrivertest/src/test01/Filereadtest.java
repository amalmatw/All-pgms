package test01;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Filereadtest {
	
	WebDriver d;
	
	@BeforeTest
	public void setup()
	{
	WebDriverManager.chromedriver().setup();
	ChromeOptions c=new ChromeOptions();
	c.addArguments("--remote-allow-origins=*");
	d=new ChromeDriver(c);
	}
	
//	@BeforeMethod
//	public void url()
//	{
//		d.get("https://contributor-accounts.shutterstock.com/login?next=%2Foauth%2Fauthorize%3Fstate%3Dcd81d8ecc25d35230163487229a92aa0%26redirect_uri%3Dhttps%253A%252F%252Fsubmit.shutterstock.com%252Fnext-oauth%252Fcallback%253Flanding_page%253D%25252Fdashboard%2526realm%253Dcontributor%26scope%3Dlicenses.create%2520licenses.view%2520organization.view%2520purchases.view%2520purchases.create%2520user.edit%2520user.email%2520user.view%2520user.address%2520organization.address%2520collections.view%2520collections.edit%2520media.upload%2520media.submit%2520media.edit%26client_id%3D778ab-6173b-842a8-74b1a-f7f3c-42288");
//		d.manage().window().maximize();
//				
//	}
	
	@Test
	public void test01() throws Exception
	{
		File f=new File("C:\\Users\\Techfriar\\OneDrive\\Desktop\\to attach\\loginid.xlsx");
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet("sheet1");
		int n=sh.getLastRowNum();
		
		for(int i=1;i<n;i++)
		{
			d.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
			String user=sh.getRow(i).getCell(1).getStringCellValue();
			String pass=sh.getRow(i).getCell(2).getStringCellValue();
			d.get("https://contributor-accounts.shutterstock.com/login?next=%2Foauth%2Fauthorize%3Fstate%3Dcd81d8ecc25d35230163487229a92aa0%26redirect_uri%3Dhttps%253A%252F%252Fsubmit.shutterstock.com%252Fnext-oauth%252Fcallback%253Flanding_page%253D%25252Fdashboard%2526realm%253Dcontributor%26scope%3Dlicenses.create%2520licenses.view%2520organization.view%2520purchases.view%2520purchases.create%2520user.edit%2520user.email%2520user.view%2520user.address%2520organization.address%2520collections.view%2520collections.edit%2520media.upload%2520media.submit%2520media.edit%26client_id%3D778ab-6173b-842a8-74b1a-f7f3c-42288");
			
			d.findElement(By.name("username")).clear();
			Thread.sleep(5000);
			d.findElement(By.name("username")).sendKeys(user);
			d.findElement(By.xpath("//*[@id=\"root\"]/div/div/main/div/div/div/div/div/form/div[2]/div[1]/span[2]/div/div/input")).clear();
			d.findElement(By.xpath("//*[@id=\"root\"]/div/div/main/div/div/div/div/div/form/div[2]/div[1]/span[2]/div/div/input")).sendKeys(pass);
			d.findElement(By.xpath("//*[@type='submit']")).click();
		}
		
	}

}
