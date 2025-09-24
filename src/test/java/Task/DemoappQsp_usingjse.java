package Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoappQsp_usingjse {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/button/buttonDisabled?sublist=4");
		//identify disabled un tf and pass the text
		WebElement check=driver.findElement(By.id("submit"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//enabling the  check box button
		js.executeScript("arguments[0].checked=true",check);
		Thread.sleep(3000);
		WebElement submit = driver.findElement(By.id("submitButton"));
		js.executeScript("arguments[0].click()",submit);
		Thread.sleep(3000);
		driver.quit();

	}

}
