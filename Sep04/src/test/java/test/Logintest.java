package test;

import java.io.File;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.Baseclass;
import page.Loginpage;
import util.Excelhandler;
import util.Screenshot;

public class Logintest extends Baseclass {
	
	@BeforeMethod
	public void url()
	{
		d.get("https://staging.danti.search.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test
	public void logint()
	{
		et=er.createTest("Login verification");
	Loginpage lp=new Loginpage(d);	
	String path="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\searchlogin.xlsx";
	String sheet="Sheet1";
	int counter=Excelhandler.counter(path,sheet);
	
	for(int i=1;i<=counter;i++)
	{
		String user=Excelhandler.details(path,sheet,i,0);
		String pass=Excelhandler.details(path,sheet,i,1);
		
		lp.credentails(user,pass);
	}
	
	}
	
	@AfterMethod
	public void report(ITestResult I) throws Exception
	{
		if(I.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL, "Failed test"+I.getName());
			et.log(Status.FAIL, "Failed reason"+I.getThrowable());
			String path=Screenshot.sht(d,I.getName());
			et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
		}
		else if(I.getStatus()==ITestResult.SUCCESS)
		{
			et.log(Status.PASS, "Passed tests"+I.getName());
		}
		else if(I.getStatus()==ITestResult.SKIP)
		{
			et.log(Status.SKIP, "Skipped test"+I.getName());
		}
	}
	
	@AfterTest
	public void end()
	{
		er.flush();
		d.close();
	}

}
