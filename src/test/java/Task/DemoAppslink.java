package Task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverInfo;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAppslink {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/");
		//
        driver.findElement(By.xpath("//p[contains(text(),'UI Testing Concepts')]")).click();
        Thread.sleep(30000);
        //identify the link text and click on it
        driver.findElement(By.xpath("//section[text()='Link']")).click();
        Thread.sleep(30000);
        
	}

}
