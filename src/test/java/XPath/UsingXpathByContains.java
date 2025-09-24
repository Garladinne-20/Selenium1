package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByContains {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.facebook.com/");
		//identify forgtten pwd link and click on it
		//using x path by contains using text
		driver.findElement(By.xpath("//a[contains(text(),'Forgotten password?')]")).click();
		//identify tf and pass the phno
		//using xpath by contains using attribute
		driver.findElement(By.xpath("//input[contains(@placeholder,'Email')]")).sendKeys("9391148836");
		//identify search btn and click on it
		driver.findElement(By.xpath("//button[contains(@id,\'did_submit\')]")).click();
		Thread.sleep(3000);
		driver.quit();
		

	}

}
