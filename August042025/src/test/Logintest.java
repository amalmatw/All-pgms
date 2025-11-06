package test;

import java.io.File;
import java.io.IOException;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import Page.Loginpage;
import utilities.Excelhandler;
import utilities.Screenshot;

public class Logintest extends Baseclass {
	
	@BeforeMethod
	public void url()
	{
		d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		et=er.createTest("Signup verification");
		Loginpage lp=new Loginpage(d);
		String location="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\Test01.xlsx";
		String sheet="Sheet1";
		int rowcount=Excelhandler.rowcounter(location,sheet);
		for(int i=1;i<=rowcount;i++)
		{
			String user=Excelhandler.details(location, sheet,i,0);
			String pass=Excelhandler.details(location, sheet,i,1);
			
			lp.signin(user,pass);
		}
		
		
		
	}
	
	@AfterMethod
	public void report(ITestResult I) throws Exception
	{
		if(I.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL,"Failed test "+I.getName());
			et.log(Status.FAIL, "Reason "+I.getThrowable());
			String path=Screenshot.shot(d,I.getName());
			et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
		}
		
		else if(I.getStatus()==ITestResult.SKIP)
		{
			et.log(Status.SKIP, "Skipped test "+I.getName());
		}
		else if(I.getStatus()==ITestResult.SUCCESS)
		{
			et.log(Status.PASS, "Passed test "+I.getName());
		}
	}
	
	@AfterTest
	public void end()
	{
		er.flush();
		d.close();
	}

}
