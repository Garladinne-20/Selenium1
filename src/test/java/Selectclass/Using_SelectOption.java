package Selectclass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Using_SelectOption {
	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//navigate to an application
		driver.get("https://www.amazon.in/");
		//identify dropdown
		WebElement dd = driver.findElement(By.id("searchDropdownBox"));
		//create an object of select class
		Select s=new Select(dd);
		//select the option with index
		s.selectByIndex(7);
		Thread.sleep(3000);
		//select the option by value
		s.selectByValue("search-alias=apparel");
		Thread.sleep(3000);
		//select the option by using visible text
		s.selectByVisibleText("Books");
		Thread.sleep(3000);
		//fetching all the options
		//List<WebElement> options=s.getOptions();
		//for(WebElement ele:options) {
		//	System.out.println("options:"+ ele.getText());
			
		//}
		//Thread.sleep(3000);
		//fetch the all selected options
		//List<WebElement> option = s.getAllSelectedOptions();
		//for(WebElement ele:option) {
			//System.out.println("selected option:"+ ele.getText());
		//}
		//Thread.sleep(3000);
		//fetch the first selected option
		WebElement first = s.getFirstSelectedOption();
		System.out.println("first selected option:"+first.getText());
		//chevk whether the dd is multi select dd
		System.out.println("multi select dd:"+s.isMultiple());
		
		//close the window
		driver.quit();
	}

}
