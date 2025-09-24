package Task;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart {

	public static void main(String[] args) throws InterruptedException, IOException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an appliction
		driver.get("https://www.flipkart.com/mobile-phones-store?");
		Thread.sleep(3000);
		WebElement mouseovering = driver.findElement(By.xpath("//span[text()='Women']"));
		Actions act=new Actions(driver);
		act.moveToElement(mouseovering).perform();
		Thread.sleep(3000);
		WebElement click = driver.findElement(By.xpath("//a[text()='Gowns']"));
		act.click(click).perform();
		Thread.sleep(3000);
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Siddu/FlipKart.png");
		FileUtils.copyFile(src, dest);
		WebElement price = driver.findElement(By.xpath("//div[text()='₹285']"));
		System.out.println(price.getText());
		Thread.sleep(3000);
		driver.quit();

	}

}
