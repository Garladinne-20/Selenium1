package Utilizing_TakesScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakeScreenShot_Webpage {

	public static void main(String[] args) throws IOException, InterruptedException {
		// launch the browser
		WebDriver driver=new ChromeDriver();
		//maximize the window
		driver.manage().window().maximize();
		//impicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//navigate to an application
		driver.get("https://www.swiggy.com/");
		Thread.sleep(3000);
		//takes the screenshot of the webpage
		//step 1:downcast takes screenshot<<i>> with the web driver<<i>>ref variable
		TakesScreenshot ts=(TakesScreenshot)driver;
		//step 2:take the screenshot and store it in temp file
		File src=ts.getScreenshotAs(OutputType.FILE);
		//step 3:create a new empty file
		//File dest=new File("./Screenshot/Swiggy.png");
		File dest=new File("./Siddu/Swiggy.png");
        //step 4:copy the screenshot from src to dest
		//FileHandler.copy(src, dest);
		FileUtils.copyFile(src, dest);//to create default folder
		driver.quit();
		

	}

}
