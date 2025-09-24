package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handlingdisabled_elements {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("file:///C:/Users/Welcome/Desktop/Samplewebpage.html");
		//identify disabled un tf and pass the text
		WebElement un=driver.findElement(By.id("user"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=arguments[1]",un,"selenium");
		Thread.sleep(3000);
		//identify the login button and click on it
		WebElement login = driver.findElement(By.id("login"));
		//enabling the button
		js.executeScript("arguments[0].checked=true",login);
		login.click();
		Thread.sleep(3000);
		driver.quit();

	}

}
