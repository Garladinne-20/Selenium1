package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRelativepath {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the web page
		driver.manage().window().maximize();
		//navigate to the appliction
		driver.get("file:///C:/Users/Welcome/Desktop/Samplewebpage.html");
		
		//identify the username textfield and pass the text
		driver.findElement(By.xpath("//input[1]")).sendKeys("selenium");
		
		//identify the password textfield and pass the text
		driver.findElement(By.xpath("//input[2]")).sendKeys("abc123");
		Thread.sleep(3000);
		
		//identify the forgotten password and click on it
		driver.findElement(By.xpath("//a")).click();
		Thread.sleep(3000);
		driver.quit();

	}

}
