package application.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	//Locators
	@FindBy(xpath = "//input[@id=\"emailId\"]") WebElement emailid;
	@FindBy(xpath = "//input[@id=\"password\"]")WebElement password;
	@FindBy(xpath = "//button[text() = \"Login\"]") WebElement login;
	
	
	//Methods
	
	public void emailidANDpassword(String email, String pwd)
	{
		emailid.sendKeys(email);
		password.sendKeys(pwd);
		login.click();
	}
}
