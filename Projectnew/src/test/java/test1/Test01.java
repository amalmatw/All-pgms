package test1;

import java.io.File;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base1.Baseclass;
import page1.Page01;
import util1.Excelhandler;
import util1.Screenshot;

public class Test01 extends Baseclass {
	
	@Test(priority =1) 
	public void titleverification()
	{
		et=er.createTest("Title verification");
		Page01 pg=new Page01(d);
		pg.titlever();
	}
	
	@Test(priority=2)
	public void loginverification()
	{
		et=er.createTest("Login verification");
		String filepath="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\deals.xlsx";
		String Sheet="Sheet1";
		int cc=Excelhandler.lstrowcount(filepath,Sheet);
		System.out.println(cc);
		for(int i=0;i<=cc;i++)
		{
			String user=Excelhandler.details(filepath, Sheet, i, 1);
			String pass=Excelhandler.details(filepath, Sheet, i, 2);
			Page01 pg1=new Page01(d);
			pg1.loginverification(user,pass);
		}
		
		
	}
	
	@AfterMethod
	public void report12(ITestResult I) throws Exception
	{
		if(I.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL,"Failed test case"+I.getName());
			et.log(Status.FAIL, "Failed reason"+I.getThrowable());
			
			String pth=Screenshot.details(I.getName(), d);
			
			et.addScreenCaptureFromPath(new File(pth).getAbsolutePath());
		}
		
		else if(I.getStatus()==ITestResult.SKIP)
		{
			et.log(Status.SKIP,"Skipped test"+I.getName());
		}
		else if(I.getStatus()==ITestResult.SUCCESS)
		{
			
		}
	}
	
	@AfterTest
	public void finish()
	{
		er.flush();
		d.close();
}

}
