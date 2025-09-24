package Testng_usingHelperAttribute;

import org.testng.annotations.Test;

public class Dependsonmethod {
	@Test(dependsOnMethods = "register")
	public void login() {
		System.out.println("login");
	}
	@Test
	public void register() {
		System.out.println("register");
	}
	@Test
	public void create() {
		System.out.println("create");
	}
	

}
