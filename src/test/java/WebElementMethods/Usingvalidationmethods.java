package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Usingvalidationmethods {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		//identify search tf
		WebElement search=driver.findElement(By.name("q"));
		//check whether search tf is displayed on the webpage
		if(search.isDisplayed()) {
			search.sendKeys("mobile");
		}
		else {
			System.out.println("element is not displayed on the webpage");
		}
		//check whether search icon id displayed on the webpage
		WebElement icon=driver.findElement(By.xpath("//*[name()='svg'][@width=\"24\"]"));
		if(icon.isEnabled()) {
			System.out.println("search icon is enabled");		}
		else {
			System.out.println("search icon is not enable");
			
		}
		//navigate to demowebshop application
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		WebElement radiobtn=driver.findElement(By.id("pollanswers-2"));
		radiobtn.click();
		if(radiobtn.isSelected()) {
			System.out.println("radiobtn is selected");
		}
		else {
			System.out.println("radiobtn is not selected");
			
		}
		//close the window
		driver.quit();
		
		

	}

}
