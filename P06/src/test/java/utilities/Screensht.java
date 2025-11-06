package utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Screensht {
	
	public static String shot(WebDriver d, String name) throws Exception 
	{
		
		File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		String sspath="./Screenshot/"+name+".png";
		FileHandler.copy(src, new File(sspath));
		return sspath;
		
	}
}
