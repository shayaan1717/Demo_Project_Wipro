package com.DifferentPages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;

//	Constructor
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

//	Locators

	// Header
	By admin_Btn = By.xpath("//a[normalize-space()='Admin']");
	By contact_btn = By.xpath("//a[@class='nav-link'][normalize-space()='Contact']");
	By location_btn = By.xpath("//a[normalize-space()='Location']");
	By amenities_btn = By.xpath("//a[normalize-space()='Amenities']");
	By booking_btn = By.xpath("//a[@class='nav-link'][normalize-space()='Booking']");
	By rooms_btn = By.xpath("//a[@class='nav-link'][normalize-space()='Rooms']");

//	Action Methods

	// Header Click
	public void clickAdmin() {
		driver.findElement(admin_Btn).click();
	}

	public void clickContact() {
		driver.findElement(contact_btn).click();
	}

	public void clickLocation() {
		driver.findElement(location_btn).click();
	}

	public void clickAmenties() {
		driver.findElement(amenities_btn).click();
	}

	public void clickBooking() {
		driver.findElement(booking_btn).click();
	}

	public void clickRooms() {
		driver.findElement(rooms_btn).click();
	}

//Locators

	// Contact Related
	@FindBy(xpath = "//input[@id='name']")
	WebElement name_Contact;
	@FindBy(xpath = "//input[@id='email']")
	WebElement email_Contact;
	@FindBy(xpath = "//input[@id='phone']")
	WebElement phone_Contact;
	@FindBy(xpath = "//input[@id='subject']")
	WebElement subject_Contact;
	@FindBy(xpath = "//textarea[@id='description']")
	WebElement textArea_Contact;
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement btn_Contact_Click;

//Action Method
	// Contact
	public void enterName(String name) {
		name_Contact.sendKeys(name);
	}

	public void enterEmail(String email) {
		email_Contact.sendKeys(email);
	}

	public void enterPhone(String phone) {
		phone_Contact.sendKeys(phone);
	}

	public void enterSubject(String subject) {
		subject_Contact.sendKeys(subject);
	}

	public void enterTextArea(String textArea) {
		textArea_Contact.sendKeys(textArea);
	}
	
	public void clickSubmit() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", btn_Contact_Click);
		wait.until(ExpectedConditions.elementToBeClickable(btn_Contact_Click)).submit();
	}
	
	/*
	public void clickSubmit() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Scroll the button into view
	    ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", btn_Contact_Click);

	    // Wait until the button is clickable
	    wait.until(ExpectedConditions.elementToBeClickable(btn_Contact_Click));

	    // OPTIONAL: Wait for any overlay/popups to disappear 
	    // Example overlay locator (update as per actual overlay in your app)
	    // By overlay = By.id("overlayId");
	    // wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));

	    try {
	        // Try normal Selenium click
	        btn_Contact_Click.submit();
	    } catch (ElementClickInterceptedException e) {
	        // If still intercepted, fallback to Javascript click
	        e.printStackTrace();
	    }
	}
	*/

	

}
