package DataDriven_testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Handling_DatainPropertyfile {

	public static void main(String[] args) throws IOException {
		// step:1 convert physical file to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/Data.properties");
		//step2:create obj of properties
		Properties prop=new Properties();
		//step3:load the data from java obj to prop obj
		prop.load(fis);
		//step4:fetch the data from prop obj using key
		String Data=prop.getProperty("url");
		System.out.println(Data);
		
		String Data1=prop.getProperty("browser");
		System.out.println(Data1);
		
		String Data2=prop.getProperty("username");
		System.out.println(Data2);
		
		String Data3=prop.getProperty("password");
		System.out.println(Data3);
		
		String Data4=prop.getProperty("timeouts");
		System.out.println(Data4);
		
		
	}

}
