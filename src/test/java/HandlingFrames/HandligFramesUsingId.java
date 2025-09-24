package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandligFramesUsingId {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an appliation
		driver.get("https://www.zomato.com/restaurant.reviews");
		Thread.sleep(3000);
		//identify the login link
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(3000);
		//swithch the driver tocontrol the frame
		driver.switchTo().frame("auth-login-ui");
		Thread.sleep(3000);
		//identify phn tf
		driver.findElement(By.xpath("//input[@type=\"number\"]")).sendKeys("9347279410");
		Thread.sleep(3000);
		//identify close the frame
		driver.findElement(By.xpath("//h2[text()='Login']/following-sibling::i")).click();
		Thread.sleep(3000);
		//switch to the main page
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		WebElement back = driver.findElement(By.xpath("//span[text()='Back to home']"));
		System.out.println(back.getText());
		Thread.sleep(3000);
		driver.quit();
		
		

	}

}
