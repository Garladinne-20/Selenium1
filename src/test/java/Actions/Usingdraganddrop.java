package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Usingdraganddrop {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		//amount of debit
		WebElement source = driver.findElement(By.xpath("//a[text()=' 5000 ']"));
		WebElement target = driver.findElement(By.id("amt7"));
		Actions act=new Actions(driver); 
		act.dragAndDrop(source, target).perform();
		//amount of credit
	    WebElement source1 = driver.findElement(By.id("fourth"));
		WebElement target1 = driver.findElement(By.id("amt8"));
		act.dragAndDrop(source1, target1).perform();
		//account of debit
		WebElement source2 = driver.findElement(By.id("credit2"));
		WebElement target2 = driver.findElement(By.id("bank"));
		act.dragAndDrop(source2, target2).perform();
		//account of debit
		WebElement source3 = driver.findElement(By.id("credit1"));
		WebElement target3 = driver.findElement(By.id("loan"));
		act.dragAndDrop(source3, target3).perform();
		Thread.sleep(3000);
		WebElement perfect = driver.findElement(By.xpath("//a[text()='Perfect!']"));
		System.out.println(perfect.getText());
		//close the browser
		driver.quit();
		
		
		
	

	}

}
