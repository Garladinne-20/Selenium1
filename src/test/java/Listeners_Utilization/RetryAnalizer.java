package Listeners_Utilization;

import org.testng.Assert;
import org.testng.annotations.Test;


public class RetryAnalizer {
	@Test(Listeners_Utility.Retry_Analizer.class)
	public void retry() {
		System.out.println("Test");
		Assert.fail();
	}

}
