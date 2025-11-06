package Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import PageClass.Danticontact;

public class Excelhandler {
	
	

	public static String values(String path, String sheet, int r, int c) {
		
		// TODO Auto-generated method stub
		try
		{
			File f=new File(path);
			FileInputStream f1=new FileInputStream(f);
			XSSFWorkbook wb=new XSSFWorkbook(f1);
			
			XSSFCell cell=(XSSFCell)wb.getSheet(sheet).getRow(r).getCell(c);
			
			if(cell.getCellType()==CellType.STRING)
			{
				return cell.getStringCellValue();
			}
			else
			{
				return cell.getRawValue();
			}
		}
			catch (Exception e)
			{
				return "";
			}
		
	}

	public static int lcount(String path, String sheet) {
		// TODO Auto-generated method stub
		try {
			
			File f=new File(path);
			FileInputStream f1=new FileInputStream(f);
			XSSFWorkbook wb=new XSSFWorkbook(f1);
			XSSFSheet sh=wb.getSheet(sheet);

			return sh.getLastRowNum();
			
			}
			catch (Exception e)
			{
				return 0;
			}
	}

}
