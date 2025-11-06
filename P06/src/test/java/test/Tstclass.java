package test;



import java.io.File;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.Base01;
import page.Pgclass;
import utilities.Excelhandler;
import utilities.Screensht;

public class Tstclass extends Base01{
	
	@Test 
	public void test1()
	{
    et=er.createTest("titleverification");
    Pgclass pg=new Pgclass(d);
    pg.titleverification();
    
    	}
	
	@Test
	public void test2() throws Exception
	{
		et=er.createTest("login verification");
		String location="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\deals.xlsx";
		String sheet="Sheet1";
		int trcount=Excelhandler.lstrw(location,sheet);
		System.out.println(trcount);
		Pgclass pg1=new Pgclass(d);
		for(int i=1;i<=trcount;i++)
		{
			String user=Excelhandler.details(location, sheet,i,1);
			String pass=Excelhandler.details(location, sheet,i,2);
			pg1.login(user,pass);
			String result=pg1.resultverify()? "Pass" : "Fail";
			
			Excelhandler.write(location, sheet, i, 3, result);
			
			
			
			
		}
		
						
	}

	@AfterMethod
	public void reportset(ITestResult I) throws Exception
	{
		if(I.getStatus()==ITestResult.FAILURE)
		{
			et.log(Status.FAIL, "Failed test"+I.getName());
			et.log(Status.FAIL, "Resaon for failure"+I.getThrowable());
			
			String path=Screensht.shot(d,I.getName());
			et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
		}
		else if(I.getStatus()==ITestResult.SKIP)
		{
			et.log(Status.SKIP,"Skipped test"+I.getName());
		}
		else if(I.getStatus()==ITestResult.SUCCESS)
		{
			et.log(Status.PASS,"Passed test"+I.getName());
		}
		
		
	}
	
	@AfterTest
	public void finish()
	{
		er.flush();
		d.close();
	}
}
