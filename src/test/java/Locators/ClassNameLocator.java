package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassNameLocator {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.facebook.com/");
		//identify the username text field and pass the text
		driver.findElement(By.className("_55r1")).sendKeys("selenium");
		//identify the password text field and pass the text
		driver.findElement(By.className("_9npi")).sendKeys("abc123");
		//identify the login button and click on it
		driver.findElement(By.className("_51sy")).click();
		Thread.sleep(3000);
		driver.quit();


	}

}
