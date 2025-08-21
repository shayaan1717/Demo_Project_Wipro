package com.DifferentPages;

	
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
		
	WebDriver driver;
		
//		Constructor
		public LoginPage(WebDriver driver){
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		
//		Locators
		@FindBy(xpath = "//input[@id='username']")
		WebElement inp_Login;
		
		@FindBy(xpath = "//input[@id='password']")
		WebElement inp_Password;
		
		@FindBy(xpath = "//button[@id='doLogin']")
		WebElement btn_Login;


//		Action Methods
		public void userNameInput(String user) {
			inp_Login.sendKeys(user);
		}
		
		public void userPassword_Input(String pass) {
			inp_Password.sendKeys(pass);
		}
		
		public void clickLoginBtn() {
			btn_Login.click();
		}
}

