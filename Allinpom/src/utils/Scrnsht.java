package utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class Scrnsht {
	

	
	public static String shot(WebDriver d, String name) throws Exception
	{
		File src=((TakesScreenshot)d).getScreenshotAs(OutputType.FILE);
		String path="./Screenshot/"+name+".png";
		FileHandler.copy(src, new File(path));
		return path;
		
	}



}
