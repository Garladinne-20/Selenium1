package Pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObjectModel.LoginPompage;

public class Loginpage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		Thread.sleep(3000);
		LoginPompage l=new LoginPompage(driver);
		l.getNameTF().sendKeys("selenium");
		
		l.getEmailTF().sendKeys("selenium@gmail.com");
		Thread.sleep(3000);
		
		l.getPassword().sendKeys("abc@123");
		Thread.sleep(3000);
		
		l.getregisterbtn().click();
		Thread.sleep(3000);
	}

}
