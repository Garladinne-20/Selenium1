package BaseclassUtilization;

import org.testng.annotations.Test;

import BaseClassUtility.Baseclass;

public class Testscript extends Baseclass {
	@Test
	public void create() {
		System.out.println("test create");
	}
	@Test
	public void modify() {
		System.out.println("test modify");
	}

}
