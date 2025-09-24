package TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
	@Test
	public void Demo()
	{
		System.out.println("message");
		Reporter.log("msg");
		Reporter.log("msg", true);
	}
   

	

}
