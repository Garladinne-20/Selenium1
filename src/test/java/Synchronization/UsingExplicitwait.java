package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingExplicitwait {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//imlicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//naviagte to an application
		driver.get("https://shoppersstack.com/");
		//find login btn and click on it
		WebElement login=driver.findElement(By.id("loginBtn"));
		//exlicit wait using visability of element
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(login));
		login.click();
		//explicit wait using title
		wait.until(ExpectedConditions.titleContains("ShoppersStack | Login"));
		System.out.println("got the title");
		//explicit wait using clickable of element
		driver.findElement(By.id("Email")).sendKeys("abc123@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("abc123");
		WebElement loginbtn=driver.findElement(By.id("Login"));
		wait.until(ExpectedConditions.elementToBeClickable(loginbtn));
		loginbtn.click();
		Thread.sleep(3000);
		//close the window
		driver.quit();
		

	}

}
