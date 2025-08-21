package PracticeDay2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataIntoExcel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException,NullPointerException {
	
	//write the data into excel file
	FileInputStream fis=new FileInputStream("C:\\Users\\hp\\eclipse-workspace\\AdvanceSeleniumPractice\\src\\test\\resources\\FileUtility\\TestScript.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("organizations");
	Row row=sh.getRow(1);
	Cell cell=row.createCell(2);
	cell.setCellValue("https://qspiders.com/");
	
	//Save the data into excel file
	FileOutputStream fos=new FileOutputStream("C:\\Users\\hp\\eclipse-workspace\\AdvanceSeleniumPractice\\src\\test\\resources\\TestScript.xlsx");
	wb.write(fos);
	wb.close();
	
	}
}
