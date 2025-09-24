package DataDriven_testing;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WritebackData {

	public static void main(String[] args) throws IOException {
		// convert physical file to java obj
		FileInputStream fis=new FileInputStream("./src/test/resources/Data.properties");
        //create an object of properties
		Properties p=new Properties();
		//load properties obj
		p.load(fis);
		//enter the data to properties obj
		p.put("subject", "selenium");
		//convert properties obj to physical file
		FileOutputStream fos=new FileOutputStream("./src/test/resources/Data.properties");
		//save the property file
		p.store(fos, "updated");
	}

}
