package testpackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import pagepackage.Assetgeneral;
import pagepackage.Loginp;
import utilitiespackage.Excelutil;

public class AssetG extends Baseclass
{
	WebDriver d;
	public void asseticon()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(45));
		Loginp lp1=new Loginp(d);
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		String path="C:\\Users\\Techfriar\\OneDrive\\Desktop\\New folder\\danti\\login.xlsx";
		String sheet="Sheet1";
		int rowcount=Excelutil.lastrowcount(path,sheet);
		System.out.println(rowcount);
		
		for(int i=1;i<=rowcount;i++)
		{
			String user=Excelutil.excelvalues(path, sheet,i,0);
			String pass=Excelutil.excelvalues(path,sheet,i,1);
			lp1.Login(user, pass);
			
		}
		
		Assetgeneral Asg=new Assetgeneral();
		Asg.assetGe();
		
	}

}
