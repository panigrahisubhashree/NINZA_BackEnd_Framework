package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToReadMultipleDataFromExcelFileAndReadAllAtATime {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\org.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("sheet1");
		
		int rowcount = sh.getLastRowNum();
		
		for(int i=0; i<=rowcount; i++) {
			Row row = sh.getRow(i);
		String column1 = row.getCell(0).toString();
		String column2 = row.getCell(1).toString();
		System.out.println(column1+ "\t"+column2);
			
		}
		wb.close();

	}

}
