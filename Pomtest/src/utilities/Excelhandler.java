package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

public class Excelhandler {
	
	public static int rowcount(String sheet, String location)
	{
		try {
			File f=new File(location);
			
			FileInputStream f1=new FileInputStream(f);	
			XSSFWorkbook wb=new XSSFWorkbook(f1);
			XSSFSheet sh=wb.getSheet(sheet);
			
			int rn=sh.getLastRowNum();
			
			return rn;
			
			
		}
		catch(Exception e)
		{
			return 0;
		}
	
		
	}
 public static String details(String location, String sheet, int r,int c)
 {
	 try
	 {
	 File f=new File(location);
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
 
 public static void writedetails(String location, String sheet, int r,int c, String result)
 {
	 try
	 {
	 File f=new File(location);
	 FileInputStream f1=new FileInputStream(f);
	 XSSFWorkbook wb=new XSSFWorkbook(f1);
	 XSSFSheet sh=wb.getSheet(sheet);
	 XSSFCell cell=(XSSFCell)sh.getRow(r).createCell(c);
	 
	 cell.setCellValue(result);
	 
	 FileOutputStream fos=new FileOutputStream(location);
	 wb.write(fos);
	 
	 }
	 catch(Exception e)
	 {
		 
	 }
 }
}
