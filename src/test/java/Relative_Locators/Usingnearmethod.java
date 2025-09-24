package Relative_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Usingnearmethod {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		//identify the cart button
		WebElement cart=driver.findElement(By.linkText("Cart"));
		Thread.sleep(3000);
		WebElement login=driver.findElement(RelativeLocator.with(By.tagName("a")).near(cart));
		login.click();
		Thread.sleep(3000);
		//close the window
		driver.quit();
	
		

	}

}
