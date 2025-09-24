package HandlingPopup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFileUploadUsingSendkeys {

	public static void main(String[] args) throws InterruptedException  {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("https://the-internet.herokuapp.com/upload");
		Thread.sleep(3000);
		driver.findElement(By.id("file-upload")).sendKeys("C:\\\\Users\\\\Welcome\\\\Desktop\\\\Samplewebpage.html");
		Thread.sleep(3000);
		driver.quit();
		
	}

}
