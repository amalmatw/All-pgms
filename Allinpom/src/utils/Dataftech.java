package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Dataftech {

	public static int numcount(String location, String sheet) 
	{
		try {
			File f=new File(location);
			FileInputStream f1=new FileInputStream(f); 
			XSSFWorkbook Wb=new XSSFWorkbook(f1);
			XSSFSheet sh=Wb.getSheet(sheet);
			int count=sh.getLastRowNum();
			return count;
		}
		catch(Exception e)
		{
			return 0;
		}
	
	}
	
	public static String details(String location,String sheet, int r, int c )
	{
		try {
			
		
		File f=new File(location);
		FileInputStream f1=new FileInputStream(f); 
		XSSFWorkbook Wb=new XSSFWorkbook(f1);
		XSSFSheet sh=Wb.getSheet(sheet);
		XSSFCell cell=sh.getRow(r).getCell(c);
		if(cell.getCellType()==CellType.STRING)
		{
			return sh.getRow(r).getCell(c).getStringCellValue();
		}
		else
		{
		return sh.getRow(r).getCell(c).getRawValue();
		}
		}
		catch (Exception e) 
		{
			return "0";
		}
	}
	
}
