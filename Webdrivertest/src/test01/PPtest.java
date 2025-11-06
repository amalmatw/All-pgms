package test01;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class PPtest {
	
	@Parameters({"a"})
	@Test
	public void set(String a)
	{
		System.out.println(a);
	}

}
