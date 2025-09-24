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

public class Amazon {

	public static void main(String[] args) throws InterruptedException, IOException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//naviagte to an application
		driver.get("https://shoppersstack.com/");
		Thread.sleep(3000);
		//mouse over on kids
		WebElement mouseovering = driver.findElement(By.id("kids"));
		Actions act=new Actions(driver);
		act.moveToElement(mouseovering).perform();
		Thread.sleep(3000);
		//click on t shirt
		driver.findElement(By.xpath("//a[text()='T-Shirts']")).click();
		Thread.sleep(3000);
		//identify first product and click on it
		driver.findElement(By.xpath("//span[text()='Boys Printed Pure Cotton T Shirt ']")).click();
		Thread.sleep(3000);
		//identify compare button and click on it
		driver.findElement(By.id("compare")).click();
		Thread.sleep(3000);
		//navigate to amazon application
		driver.switchTo().defaultContent();
		driver.get("https://Amazon.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobiles");
		Thread.sleep(3000);
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("./Siddu/Amazon.png");
		FileUtils.copyFile(src, dest);
		Thread.sleep(3000);
		//close the window
		driver.quit();
		

	}

}
