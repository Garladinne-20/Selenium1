package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class UsingFluentWait {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("https://shoppersstack.com/");
        //fluent wait
        FluentWait<WebDriver>wait=new FluentWait<WebDriver>(driver);
        wait.withTimeout(Duration.ofSeconds(20));
        wait.pollingEvery(Duration.ofSeconds(20));
        wait.ignoring(Exception.class);
        WebElement loginbtn=driver.findElement(By.id("Login"));
		wait.until(ExpectedConditions.elementToBeClickable(loginbtn));
		loginbtn.click();
        Thread.sleep(3000);
        //close the window
        driver.quit();
		

	}

}
