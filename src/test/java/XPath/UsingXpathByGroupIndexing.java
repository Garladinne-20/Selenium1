package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByGroupIndexing {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.facebook.com/");
		//identify un tf using group indexing
		driver.findElement(By.xpath("(//input)[3]")).sendKeys("selenium");
		//identify pwd using group indexing
		driver.findElement(By.xpath("(//input)[4]")).sendKeys("abc123");
		//identify loginbutton using group indexing
		driver.findElement(By.xpath("//button")).click();
		Thread.sleep(3000);
		driver.quit();

	}

}
