package BaseClassUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Base_Class1 {
	WebDriver driver=null;
	@BeforeSuite
	public void bs() {
		System.out.println("bs-connecting to database");
	}
	@AfterSuite
	public void as() {
		System.out.println("as-disconnect to database");
	}
	@BeforeTest
	public void bt() {
		System.out.println("bt-config parallel");
	}
		
	@BeforeClass
	public void bc() throws InterruptedException {
    //launch the browser
	driver=new ChromeDriver();
    //maximize the window
    driver.manage().window().maximize();
	//implicit wait
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    //navigate to application
    driver.get("https://www.facebook.com/");
    Thread.sleep(3000);
    }
	@BeforeMethod
	public void bm() throws InterruptedException {
		//identify the username
		driver.findElement(By.id("email")).sendKeys("selenium");
		Thread.sleep(3000);
		//identify the password tf
		driver.findElement(By.id("pass")).sendKeys("abc@123");
		Thread.sleep(3000);
		//identify login button
		driver.findElement(By.xpath("//button[text()='Log in']")).click();
		Thread.sleep(3000);
	}
	@AfterMethod
	public void am() {
		System.out.println("am-logout");
	}
	@AfterTest
	public void at() {
		System.out.println("at-parallel");
	}
	
	@AfterClass
	public void ac() {
		driver.quit();
		System.out.println("at-quit");
	}
}
    