package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingGetterMethod {

	public static void main(String[] args) {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.facebook.com/");
		//identify forgotten
		WebElement forgotten=driver.findElement(By.linkText("Forgotten password?"));
		//fetch the get text
		System.out.println("visible text:"+forgotten.getText());
		//fetch the tagname
		System.out.println("tagname:"+forgotten.getTagName());
		//fetch the attribute value
		System.out.println("attribute value:"+forgotten.getAttribute("id"));
		//fetch the size of the element
		System.out.println("size of the element:"+forgotten.getSize());
		//fetch the location of the element
		System.out.println("loc of the element:"+forgotten.getLocation());
		//fetch the size and loc of the element
		System.out.println(forgotten.getRect().getDimension());
		System.out.println(forgotten.getRect().getPoint());
		//fetch the css value
		System.out.println(forgotten.getCssValue("color"));
		//close the window
		driver.quit();
		
		

	}

}
