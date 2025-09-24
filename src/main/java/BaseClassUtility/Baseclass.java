package BaseClassUtility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Baseclass {
	@BeforeSuite
	public void bc() {
		System.out.println("bs-connect to the db");
	}
	@AfterSuite
	public void as() {
		System.out.println("as-disconnect to the db");
	}
	@BeforeTest
	public void bt() {
		System.out.println("bt-configuring parallel exe");
	}
	@AfterTest
	public void at() {
		System.out.println("at-close parallel exe");
	}
	@BeforeClass
	public void bs() {
		System.out.println("bs-launch the browser");
	}
	@AfterClass
	public void ac() {
		System.out.println("ac-quit the browser");
	}
	@BeforeMethod
	public void bm() {
		System.out.println("bm-login");
	}
	@AfterMethod
	public void am() {
		System.out.println("am-logout");
	}
	

}
