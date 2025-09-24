package DataDriven_testing;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Fetachthedatafromexcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//convert physical file to java obj
		FileInputStream fis=new FileInputStream("./src/test/resources/Data.xlsx");
		//fetch the workbook
		Workbook wb = WorkbookFactory.create(fis);
		//fetch the sheet
		Sheet sh = wb.getSheet("Sheet1");
		//fetch the row
		Row r = sh.getRow(1);
		//fetch the cell
		Cell c = r.getCell(1);
		//fetch the data
		 double data = c.getNumericCellValue();
		System.out.println(data);
		

	}

}
