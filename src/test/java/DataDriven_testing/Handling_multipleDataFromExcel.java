package DataDriven_testing;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
public class Handling_multipleDataFromExcel {



	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// convert physical file to java obj
		FileInputStream fis=new FileInputStream("./src/test/resources/Data.xlsx");
		
		//fetch the workbook
		Workbook wb = WorkbookFactory.create(fis);
		//fetch the sheet
		Sheet sh = wb.getSheet("sheet1");
		
		//fetch the row
		for (int i = 0; i <=sh.getLastRowNum(); i++) {
			for(int j= 0; j<sh.getRow(i).getLastCellNum(); j++) {
			
			String data = sh.getRow(i).getCell(j).toString();

			System.out.print(data + " ");
		    }
			System.out.println();
		}
		
		}

	}


     

