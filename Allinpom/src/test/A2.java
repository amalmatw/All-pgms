package test;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.A1;
import page.A3;
import utils.Dataftech;

import utils.Scrnsht;

public class A2 extends A1 {
	
	@BeforeMethod
	public void url()
	{
		d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test (priority=2)
	public void begin() throws Exception
	{
		et=er.createTest("Login validation");
		A3 ap=new A3(d);
		String location="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti deals\\admin.xlsx";
		String sheet="Sheet1";
		int count=Dataftech.numcount(location, sheet);
		
		
		for(int i=1;i<=count;i++)
		{
			
			String username=Dataftech.details(location, sheet, i,1 );
			String pass=Dataftech.details(location, sheet, i,2 );
			ap.login(username, pass);
			
		}
	}
		@Test (priority=1)
		public void test1()
		{
			et=er.createTest("Title verification");
			A3 ap=new A3(d);
			ap.titleverification();
		}
		@AfterMethod
		public void setreport(ITestResult I) throws Exception 
		{
			if(I.getStatus()==ITestResult.FAILURE)
			{
				et.log(Status.FAIL, "Failed test "+I.getName());
				et.log(Status.FAIL, "Reason "+I.getThrowable());
				
				String path=Scrnsht.shot(d,I.getName());
				et.addScreenCaptureFromPath(new File(path).getAbsolutePath());
				
			}
			else if(I.getStatus()==ITestResult.SKIP)
			{
				et.log(Status.SKIP,"Skipped test "+I.getName());
			}
			else
			{
				et.log(Status.PASS, "Success"+I.getName());
			}
			
		}
		
		@AfterTest
		public void end()
		{
			er.flush();
			d.close();
		}

	
	}


