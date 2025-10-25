package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ByUsingGetLastRowNumFetchAllDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\org.xlsx");

		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("sheet2");
		
        int rowcount = sh.getLastRowNum();
		for(int i=1; i<=rowcount ; i++) {
			Row row = sh.getRow(i);
			
			String column1value = row.getCell(0).toString();
			String column2value = row.getCell(1).toString();
			System.out.println(column1value +"\t"+column2value);
			
		}
		wb.close();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
