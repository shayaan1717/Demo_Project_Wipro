package com.hotel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.DifferentPages.HomePage;
import com.DifferentPages.LoginPage;

public class LoginTest {

	WebDriver driver;

	@BeforeClass
	public void LaunchBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationintesting.online/");
	}

	@Test(priority = 2)
	public void loginTest() {

		HomePage hp = new HomePage(driver);
		hp.clickAdmin();

		LoginPage lp = new LoginPage(driver);
		lp.userNameInput("admin");
		lp.userPassword_Input("password");
		lp.clickLoginBtn();

		Assert.assertEquals(driver.getTitle(), "Restful-booker-platform demo");
	}

	@Test(priority = 1)
	public void sendMessage() {
		HomePage hp = new HomePage(driver);

			hp.enterName("Mike");
			hp.enterEmail("mike123@gmail.com");
			hp.enterPhone("9005005685");
			hp.enterSubject("Compliment");
			hp.enterTextArea("I'm loving the stay in Shadow Meadows. I'm loving the stay in Shadow Meadows.");
	
			hp.clickSubmit();

		
	}

	@AfterClass
	public void TearDown() {
		if(driver != null)
			driver.quit();
	}
}
