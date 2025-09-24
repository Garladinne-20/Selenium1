package Testng_usingHelperAttribute;

import org.testng.annotations.Test;

public class Using_enabled {
	@Test
	public void login() {
		System.out.println("login");
	}
	@Test()
	public void register() {
		System.out.println("register");
	}
	@Test(enabled = false)
	public void create() {
		System.out.println("create");
	}

}
