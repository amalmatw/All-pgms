package test;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.Baseclass;
import page.Pageclass;
import utils.Excelhadler;
import utils.Screenshot;

public class Testclass extends Baseclass {
	
	
	@Test (priority=1)
	public void verifytest()
	{
		et=er.createTest("Title verification");
		Pageclass pg=new Pageclass(d);
		pg.vrfy();
		
	}

	@Test (priority=2)
	public void login() throws Exception
	{
		et=er.createTest("Login Verification");
		Pageclass pg=new Pageclass(d);
		String location="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti deals\\admin.xlsx";
		String sheet="Sheet1";
		int count=Excelhadler.rowcount(location, sheet);
		
		for(int i=1;i<=count;i++)
		{
			String userid=Excelhadler.details(location, sheet, i, 1);
			String password=Excelhadler.details(location, sheet, i, 2);
			d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
			String result=pg.logn(userid, password);
			Excelhadler.input(location, sheet, i, 3, result);
		}
	}
	
	@AfterMethod
	public void reportgen(ITestResult I) throws Exception
	{
		if(I.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL, "Failed test "+I.getName());
			et.log(Status.FAIL, "Reason for failure "+I.getThrowable());
			
			String path=Screenshot.scrnsht(d,I.getName());
			et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
		}
		else if(I.getStatus()==ITestResult.SKIP)
		{
			et.log(Status.SKIP,"Skipped test "+I.getName());
		}
		else
		{
			et.log(Status.PASS,"Success test "+I.getName());
		}
	}
	
	@AfterTest
	public void end()
	{
		er.flush();
		d.close();
	}
	
}
