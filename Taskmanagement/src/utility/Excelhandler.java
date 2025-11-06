package utility;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelhandler {

	public static String read(String xl,String sh,int r, int c)
	{
		try
		{
		File f=new File(xl);
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sheet=wb.getSheet(sh);
		XSSFCell cell=(XSSFCell)sheet.getRow(r).getCell(c);
		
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
	public static int lastrowcount(String xl,String sh)
	{
		try
		{
		File f=new File(xl);
		FileInputStream f1=new FileInputStream(f);
		XSSFWorkbook wb=new XSSFWorkbook(f1);
		XSSFSheet sheet=wb.getSheet(sh);
		int lastnum=sheet.getLastRowNum();
		return lastnum;
	}
		catch (Exception e)
		{
			return 0;
		}
}
}