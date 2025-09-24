package Actions;

import java.time.Duration;

import javax.swing.plaf.basic.BasicSplitPaneUI.KeyboardDownRightHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Using_RightClick {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		//identify right click element
		WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));
		//create an object of actions class and right click on an element
		Actions act=new Actions(driver);
		act.contextClick(rightclick).perform();
		Thread.sleep(3000);
		//refresh
		driver.navigate().refresh();
		//double click
		WebElement doubleclick = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
		act.doubleClick(doubleclick).perform();
		Thread.sleep(3000);
		//close the browser
		driver.quit();

	}

}
