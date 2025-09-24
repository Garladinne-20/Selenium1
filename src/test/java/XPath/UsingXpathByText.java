package XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByText {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//navigate to an application
		driver.get("https://www.facebook.com/");
		//identify header and print  the text
		WebElement header=driver.findElement(By.xpath("//h2"));
		System.out.println(header.getText());
		//identify the  un text field using x path by attribute and pass the text
		WebElement un=driver.findElement(By.xpath("//input[@data-testid=\"royal-email\"]"));
		un.sendKeys("selenium");
		//identify the pwd text field using x path by attribute and pass the text
		WebElement pwd=driver.findElement(By.xpath("//input[@type='password']"));
		pwd.sendKeys("abc123");
		//identify the login button by using x path by attribute and click login
		driver.findElement(By.xpath("//button['.=royal-login-button']")).click();
		Thread.sleep(3000);
		driver.quit();
		

	}

}
