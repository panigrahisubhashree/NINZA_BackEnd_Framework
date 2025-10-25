package practice_datadriventesting;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelFile {

	public static void main(String[] args) throws Exception {
		
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\org.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh = wb.getSheet("sheet1");
		
		Row row = sh.getRow(1);
		
		Cell cel = row.getCell(2);
		
		String data = cel.getStringCellValue();
		
		System.out.println(data);

	}

}
