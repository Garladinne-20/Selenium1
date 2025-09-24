package Listeners_Utilization;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseClassUtility.Baseclass;
@Listeners(Listeners_Utility.Listeners.class)
public class Listeners_test extends Baseclass{
	public class ListenersTest{
		@Test
		public void demo() {
			System.out.println("Listeners test");
		}
	}

}






