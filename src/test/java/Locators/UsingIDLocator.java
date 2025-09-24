package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingIDLocator {

	public static void main(String[] args) {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to the application
		driver.get("https://www.facebook.com/");
		//identify username text field and pass the text
		driver.findElement(By.id("email")).sendKeys("selenium");
		//identify password text field and pass the text
		driver.findElement(By.id("password")).sendKeys("abc123");

	}

}
