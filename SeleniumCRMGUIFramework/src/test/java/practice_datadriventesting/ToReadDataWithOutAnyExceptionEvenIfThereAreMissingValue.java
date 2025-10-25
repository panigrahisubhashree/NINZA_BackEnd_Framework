package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToReadDataWithOutAnyExceptionEvenIfThereAreMissingValue {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
		String expectedTestID = "tc_100"; //testcase 100 is not avaible 
		String data1 = " ";
		String data2 = " ";
		String data3 = " ";
		boolean flag = false;
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\org.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("sheet1");
		int rowcount = sh.getLastRowNum();
		for(int i = 0; i<=rowcount; i++) {
			String data = " ";
			try {
				data= sh.getRow(i).getCell(0).toString();
				if(data.equals(expectedTestID)){
		flag =true;
		data1 = sh.getRow(i).getCell(1).toString();
		data2 = sh.getRow(i).getCell(2).toString();
		data3 = sh.getRow(i).getCell(3).toString();
				}
			}catch(Exception e) {
				
			}
			if(flag == true) {
				System.out.println(data1);
				System.out.println(data2);
				System.out.println(data3);
				}else {
					System.out.println(expectedTestID +"data is not availabe");
				}
		}

	}

}
