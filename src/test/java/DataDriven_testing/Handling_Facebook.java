package DataDriven_testing;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handling_Facebook {

	public static void main(String[] args) throws IOException, InterruptedException {
		// step:1 convert physical file to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/Facebook.properties");
		//step2:create obj of properties
		Properties prop=new Properties();
		//step3:load the data from java obj to prop obj
		prop.load(fis);
		//fetch the data using key
		String Data=prop.getProperty("url");
		System.out.println(Data);
		
		String Data1=prop.getProperty("browser");
		System.out.println(Data1);
		
		String  Data2=prop.getProperty("username");
		System.out.println(Data2);
		
		String  Data3=prop.getProperty("password");
		System.out.println(Data3);
		
		String  Data4=prop.getProperty("timeouts");
		System.out.println(Data4);
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitwait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		//identify username tf  
		driver.findElement(By.id("email")).sendKeys(Data2);
		Thread.sleep(3000);
		//identify password tf 
		driver.findElement(By.id("pass")).sendKeys(Data3);
		Thread.sleep(3000);
		//identify login button
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		Thread.sleep(3000);
		System.out.println("login successfully");
		Thread.sleep(3000);
		driver.quit();
		

	}

}
