package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelhadler {
	
	public static int rowcount(String loc, String sheet)
	{
		try
		{
		File f=new File(loc);
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet(sheet);
		int counter=sh.getLastRowNum();
		return counter;
		
	}
		catch(Exception e)
		{
			return 0;
		}

}

	public static String details(String loc, String Sheet, int rc, int cc)
	{
		try {
			File f=new File(loc);
			FileInputStream f1=new FileInputStream(f);
			XSSFWorkbook wb=new XSSFWorkbook(f1);
			XSSFSheet sh=wb.getSheet(Sheet);
			
			CellType celtyp=sh.getRow(rc).getCell(cc).getCellType();
			
			if(celtyp==CellType.STRING)
			{
				return sh.getRow(rc).getCell(cc).getStringCellValue();
			}
			else
			{
				return sh.getRow(rc).getCell(cc).getRawValue();
			}
		}
		catch(Exception e)
		{
			return " ";
		}
	}
	
	public static void input(String loc, String sheet, int rc, int cc, String result)
	{
		try {
		File f=new File(loc);
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sh=wb.getSheet(sheet);
		
		sh.getRow(rc).getCell(cc).setCellValue(result);
		FileOutputStream fos=new FileOutputStream(loc);
		wb.write(fos);
		fos.close();
		wb.close();
		
		
		}
		catch(Exception e)
		{
			
		}
		
		
	}
		
	}
