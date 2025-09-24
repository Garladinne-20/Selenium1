package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Using_mouseovering_scoll {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		WebElement mouseovering = driver.findElement(By.xpath("//span[text()='Prime']"));
		Actions act=new Actions(driver);
		act.moveToElement(mouseovering).perform();
		Thread.sleep(3000);
		WebElement join = driver.findElement(By.linkText("Join Prime Now"));
		act.click(join).perform();
		act.scrollByAmount(0, 1200).perform();
		WebElement scroll = driver.findElement(By.xpath("//h3[text()='Prime Music']"));
		act.scrollToElement(scroll).perform();
		Thread.sleep(3000);
		
		driver.quit();
		

	}

}
