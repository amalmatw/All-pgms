package util;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

public class Excelhandler {
	
	public static int lstcount(String path, String sheet)
	{
		try {
			
		
		File f=new File(path);
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet(sheet);
		
		return sh.getLastRowNum();
		
		}
		catch(Exception e)
		{
			return 0;
		}
	}
	
	public static String details(String path, String sheet,int r, int c)
	{
		try {
			File f=new File(path);
			FileInputStream f1=new FileInputStream(f);
			XSSFWorkbook wb=new XSSFWorkbook(f1);
			XSSFSheet sh=wb.getSheet(sheet);
			
			XSSFCell cell=(XSSFCell)sh.getRow(r).getCell(c);
			
			if(cell.getCellType()==CellType.STRING)
			{
				return cell.getStringCellValue();
			}
			else
			{
				return cell.getRawValue();
			}
			
			
			
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
		
	}

}
