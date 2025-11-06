package testpackage;

import java.time.Duration;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import pagepackage.Loginp;
import utilitiespackage.Excelutil;

public class Logint extends Baseclass {

	
	@Test (enabled=true, priority =1)
	public void testcase1() throws InterruptedException
	{
		//username validation.
		Loginp lp1=new Loginp(d);
		t=r.createTest("username validation");
		String path1="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\loginuser.xlsx";
		String sheet1="Sheet1";
		int rowcount1=Excelutil.lastrowcount(path1,sheet1);
		System.out.println(rowcount1);
		for(int i=1;i<=rowcount1;i++)
		{
			String user1=Excelutil.excelvalues(path1, sheet1,i,0);
		
			lp1.testcase1(user1);
			
		}
		
	}
	
	@Test (enabled=true,priority=3)
	public void testcase2()
	{
		
		Loginp lp2=new Loginp(d);
		t=r.createTest("Login page validation");
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	String path="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\login.xlsx";
	String sheet="Sheet1";
	int rowcount=Excelutil.lastrowcount(path,sheet);
	System.out.println(rowcount);
	
	for(int i=1;i<=rowcount;i++)
	{
		String user=Excelutil.excelvalues(path, sheet,i,0);
		String pass=Excelutil.excelvalues(path,sheet,i,1);
		lp2.Login(user, pass);
		
		
	}
	}
	@Test (priority=2)
	public void testcase3() throws InterruptedException
	{
		//password validation
		
		Loginp lp3=new Loginp(d);
		t=r.createTest("Password validation");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		String path2="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\loginpassword.xlsx";
		String sheet2="Sheet1";
		int rowcount2=Excelutil.lastrowcount(path2, sheet2);
		System.out.println(rowcount2);
		for(int i=1;i<=rowcount2;i++)
		{
			
		String user2=Excelutil.excelvalues(path2, sheet2, i, 0);
		String pass2=Excelutil.excelvalues(path2, sheet2, i, 1);
		lp3.passvalidate(user2, pass2);
	}
	
		
	}
	
	
	@AfterMethod
	public void report(ITestResult Ir )
	{
		if(Ir.getStatus()==ITestResult.SUCCESS)
		{
			t.log(Status.PASS,"Passed Test case :"+Ir.getMethod());
		}
		else
		{
			t.log(Status.FAIL,"Failed Test case: "+Ir.getMethod());
			t.log(Status.FAIL,"Failure Reason: "+Ir.getThrowable());
		}
	}
	
	@AfterTest
	public void finish()
	{
		r.flush();
		d.close();
	}
	
}
