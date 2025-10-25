package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultiValueDataBasedOnExpectedCondition {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		String ExpectedTestID = "TC_02";
		String Data1 = " ";
		String Data2 = " ";
		String Data3 = " ";
		
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\org.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("sheet1");
		int rowcount = sh.getLastRowNum();
		
		for(int i = 0; i<=rowcount; i++) {
			String Data = " ";
			try {
				Data =sh.getRow(i).getCell(0).toString();
				if(Data.equals(ExpectedTestID)) {
					Data1 = sh.getRow(i).getCell(0).toString();
					Data2 = sh.getRow(i).getCell(0).toString();
					Data3 = sh.getRow(i).getCell(0).toString();
					
				}
			}catch(Exception e) {
				
			}
			System.out.println(Data1);
			System.out.println(Data2);
			System.out.println(Data3);
		}
	}

}
