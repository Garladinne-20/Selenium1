package Testng_usingHelperAttribute;

import org.testng.annotations.Test;

public class Using_threadpoolsize {
	@Test
	public void login() {
		System.out.println("login");
	}
	@Test
	public void register() {
		System.out.println("register");
	}
	@Test(threadPoolSize = 3, invocationCount = 3)
	public void create() {
		System.out.println("create");
	}
	

}
