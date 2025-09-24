package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnanElement_usingjse {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("https://www.facebook.com/");
		WebElement un=driver.findElement(By.id("email"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value=arguments[1]",un,"selenium");
		Thread.sleep(3000);
		WebElement pswd = driver.findElement(By.id("pass"));
		js.executeScript("arguments[0].value=arguments[1]",pswd,"abc123");
		Thread.sleep(3000);
        WebElement login = driver.findElement(By.name("login"));
		js.executeScript("arguments[0].checked=true",login);
		login.click();
		Thread.sleep(3000);
		driver.quit();
		
		

	}

}
