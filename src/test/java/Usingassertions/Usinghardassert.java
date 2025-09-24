package Usingassertions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Usinghardassert {
	@Test
	public void Hard() {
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
		//using hard assert
		//Assert.assertEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery");
	    //Assert.assertNotEquals(driver.getTitle(), "Online Shopping Site for Mobiles, Electronics, Furniture, Grocery");
		//Assert.assertNull(driver);//(or)Assert.assertNotNull
		//Assert.assertTrue(driver.getCurrentUrl().contains("flipkart"));
		Assert.fail();
	    //close the browser
		driver.quit();
	}
	

}
