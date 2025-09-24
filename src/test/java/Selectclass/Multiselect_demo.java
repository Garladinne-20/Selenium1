package Selectclass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multiselect_demo {

	public static void main(String[] args) throws InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicitly wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		WebElement dd = driver.findElement(By.id("select-multiple-native"));
		Select s=new Select(dd);
		//select the option using index,value and visible text
		s.selectByIndex(2);
		Thread.sleep(3000);
		s.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		Thread.sleep(3000);
		s.selectByVisibleText("Mens Casual Slim Fit...");
		Thread.sleep(3000);
		//fetch all the options
		List<WebElement> options = s.getOptions();
		for(WebElement ele:options) {
			System.out.println("all options:"+ele.getText());
		}
		Thread.sleep(3000);
		//fetch the all selected options
		List<WebElement> select = s.getAllSelectedOptions();
		for(WebElement ele:select) {
			System.out.println("select options:"+ele.getText());
		}
		Thread.sleep(3000);
		//fetch first select option
		WebElement first = s.getFirstSelectedOption();
		System.out.println("first selected option:"+first.getText());
       //deselect the option using index,value and visible text
		s.deselectByIndex(2);
		s.deselectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		//s.deselectByVisibleText("Mens Casual Slim Fit...");
		Thread.sleep(3000);
		s.deselectAll();
		System.out.println("multiple option:"+s.isMultiple());
		//close the window
		driver.quit();
		
		

	}

}
