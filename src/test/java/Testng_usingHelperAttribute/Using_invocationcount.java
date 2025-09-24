package Testng_usingHelperAttribute;

import org.testng.annotations.Test;

public class Using_invocationcount {
	@Test(invocationCount = 1)
	public void login() {
		System.out.println("login");
	}
	@Test(invocationCount = 1)
	public void register() {
		System.out.println("register");
	}
	@Test(invocationCount = 3)
	public void create() {
		System.out.println("create");
	}

}
