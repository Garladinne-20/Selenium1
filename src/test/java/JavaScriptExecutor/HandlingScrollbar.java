package JavaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingScrollbar {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
		//scroll the webpage using hardcoded coordinates
		//step 1:downcast JSE with webdriver ref variable
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//step 2:execute java script code
		js.executeScript("window.scrollBy(0,700)");
		Thread.sleep(3000);
		//scroll the webpage using element coordinates 
		WebElement ele = driver.findElement(By.xpath("//a[@aria-label='Amazon India Home']"));
		int xaxis = ele.getLocation().getX();
		int yaxis = ele.getLocation().getY();
		//js.executeScript("window.scrollBy("+xaxis+","+yaxis+")");
		//scroll the webpage using element ref variable
		//js.executeScript("arguments[0].scrollIntoView(true)",ele);
		//scroll till bottom of the webpage
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		//scroll till top of the web page
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		Thread.sleep(3000);
		driver.quit();
		

	}

}
