package testpackage;

import java.time.Duration;

import org.testng.annotations.Test;

import pagepackage.Contactp;
import pagepackage.Loginp;
import utilitiespackage.Excelutil;

public class Contactt extends Baseclass{

	@Test
	public void addcontact() 
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(45));
		Loginp lp=new Loginp(d);
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		String path="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\login.xlsx";
		String sheet="Sheet1";
		int rowcount=Excelutil.lastrowcount(path,sheet);
		System.out.println(rowcount);
		
		for(int i=1;i<=rowcount;i++)
		{
			String user=Excelutil.excelvalues(path, sheet,i,0);
			String pass=Excelutil.excelvalues(path,sheet,i,1);
			lp.Login(user, pass);
			
		}
		Contactp cp=new Contactp(d);
		
		String path1="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\danticontact.xlsx";
		String Sheeta="co";
		int lc=Excelutil.lastrowcount(path1, Sheeta);
		System.out.println(lc);
		
		
		
		for(int i=1;i<=lc;i++)
		{
			String firstname=Excelutil.excelvalues(path1, Sheeta, i, 0);
			String lastname=Excelutil.excelvalues(path1, Sheeta, i, 1);
			String mob=Excelutil.excelvalues(path1, Sheeta, i, 2);
			String email=Excelutil.excelvalues(path1, Sheeta, i, 3);
			cp.addcontactsp(firstname, lastname, mob, email);
			
			
		}
		
		
		
				
	}
	
}
