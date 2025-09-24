package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPompage {
	//declaration
	@FindBy(id="name")
	private WebElement nameTF;
	
	@FindBy(name="email")
	private WebElement emailTF;
	
	@FindBy(id="password")
	private WebElement passwordTF;
	
	@FindBy(xpath="//button[text()='Register']")
	private WebElement Registerbtn;
	
	//intialization
	public LoginPompage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//utilization
	public WebElement getNameTF() {
		return nameTF;
	}
	public WebElement getEmailTF() {
		return emailTF;
	}
	public WebElement getPassword() {
		return passwordTF;

	}
	public WebElement getregisterbtn() {
		return Registerbtn;
	}

}
