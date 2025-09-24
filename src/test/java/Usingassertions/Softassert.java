package Usingassertions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Softassert {
	@Test
	public void Soft() {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("https://www.flipkart.com/");
		//validate the webpage
		//if(driver.getTitle().contains("Online Shopping Site for Mobiles, Electronics, Furniture")) {
		//	System.out.println("test pass");
		//}
		//else {
			//System.out.println("test fail");
		//}
		//using soft assert
		SoftAssert sa=new SoftAssert();
		//sa.assertEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture");
		//sa.assertNotEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery, Lifestyle, Books & More. Best Offers!");
	    sa.assertNull(sa);
	    sa.assertAll();
	    //close the browser
	    driver.quit();
	
	}
}
	
	
	
