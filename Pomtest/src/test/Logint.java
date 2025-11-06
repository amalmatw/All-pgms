package test;



import java.io.File;
import java.io.IOException;

import javax.swing.border.EtchedBorder;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base.Base;
import page.Loginp;
import utilities.Excelhandler;
import utilities.ScreenShts;

public class Logint extends Base {
	
@Test
public void test1() throws Exception 
{
	
	et=er.createTest("Login valdation");
	String filelocation="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\deals.xlsx";
	String sheet="Sheet1";
	int cc=Excelhandler.rowcount(sheet,filelocation);
	System.out.println(cc);
	Loginp lp=new Loginp(d);
	
	for(int i=1;i<=cc;i++)
	{
		String user=Excelhandler.details(filelocation, sheet, i, 1);
		String pass=Excelhandler.details(filelocation, sheet, i, 2);
		lp.login(user, pass);
		String result=lp.resultverifcation()? "Pass": "Fail";
		Excelhandler.writedetails(filelocation, sheet, i, 3, result);
	}
	
	
}

@AfterMethod
public void reportgen(ITestResult I) throws Exception
{
	if(I.getStatus()==ITestResult.FAILURE)
	{
		et.log(Status.FAIL,"Failed test"+I.getName());
		et.log(Status.FAIL,"Reason for failure"+I.getThrowable());
		
		String path=ScreenShts.Screensht(d, I.getName());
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
public void completed()
{
	er.flush();
//	d.close();
}
}
