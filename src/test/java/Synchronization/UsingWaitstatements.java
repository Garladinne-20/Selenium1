package Synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingWaitstatements {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://shoppersstack.com/");
		Thread.sleep(3000);
		//identify login btn and click on it
		driver.findElement(By.id("loginBtn")).click();
		Thread.sleep(3000);
		//close the window
		driver.quit();

	}

}
