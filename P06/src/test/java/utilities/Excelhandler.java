package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelhandler {
	
	public static int lstrw(String path, String sheet)
	{
		try
		{
		File f=new File(path);
		FileInputStream f1=new FileInputStream (f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet(sheet);
		return sh.getLastRowNum();
		
		
		}
		catch(Exception e)
		{
			return 0;
		}
	}
	
	public static String details(String path, String sheet, int r, int c)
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
			
		}catch(Exception e)
		{
			return e.getMessage();
		}
	}
	
	public static void write(String path, String sheet, int r, int c, String result)
	{
		try
		{
		File f=new File(path);
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet(sheet);
		
		XSSFCell cl=(XSSFCell)sh.getRow(r).createCell(c);
		cl.setCellValue(result);
		
		FileOutputStream fos=new FileOutputStream(path);
		wb.write(fos);
		
		
		}
		catch(Exception e)
		{
			System.out.println(" ");
		}
		
	}

}
