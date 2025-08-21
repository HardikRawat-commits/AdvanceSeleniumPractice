package PracticeDay2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchDataFromExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
	//Fetch data from excel file	
	FileInputStream fis=new FileInputStream("C:\\Users\\hp\\eclipse-workspace\\AdvanceSeleniumPractice\\src\\test\\resources\\FileUtility\\TestScript.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("organizations");
	Row row=sh.getRow(1);
	Cell cell=row.getCell(1);
//	String cellData=cell.getStringCellValue(); //To get String format data
//	System.out.println(cellData);

	double numericCellValue=cell.getNumericCellValue();//To get Numeric format data;
	int intValue=(int) numericCellValue; //downcasting
	System.out.println(intValue);
	
	}
}
