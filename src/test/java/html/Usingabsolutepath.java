package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Usingabsolutepath {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the web page
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("file:///C:/Users/Welcome/Desktop/Samplewebpage.html");
		Thread.sleep(3000);
		
		//identify username textfield
		WebElement un=driver.findElement(By.xpath("./html/body/input[1]"));
		un.sendKeys("selenium");
		Thread.sleep(3000);
		//identify password textfield
		WebElement pwd=driver.findElement(By.xpath("./html/body/input[2]"));
		pwd.sendKeys("abc123");
		Thread.sleep(3000);
		
		//identify foregotten password
		driver.findElement(By.xpath("./html/body/a")).click();
		Thread.sleep(3000);
		
		driver.close();
		//driver.quit();
		
		
	}
	

}
