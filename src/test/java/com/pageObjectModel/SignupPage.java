package com.pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class SignupPage extends BasePage{

	public SignupPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//span[normalize-space(text()) = 'CREATE ACCOUNT']")
	WebElement createAccountButton;
	
	@FindBy(xpath = "//input[@id='firstName']")
	WebElement firstNameTextBox;
	
	@FindBy(xpath = "//input[@id='lastName']")
	WebElement lastNameTextBox;
	
	@FindBy(xpath = "//input[@id='emailAddressAuth']")
	WebElement emailAddressTextBox;
	
	@FindBy(xpath = "//select[@id='userRoleDD']")
	WebElement roleSelect;
	
	@FindBy(xpath = "//input[@id='signUpPassword']")
	WebElement signUpPasswordTextBox;
	
	@FindBy(xpath = "//input[@id='confirmPassword']")
	WebElement confirmPasswordTextBox;
	
	
	@FindBy(xpath = "//button[@id='secondary']")
	WebElement signupButton;
	
	
	public void clickCreateNewAccount() {
		createAccountButton.click();
	}
	
	public void enterFirstName(String fname) {
		firstNameTextBox.sendKeys(fname);
	}
	
	public void enterLastName(String lname) {
		lastNameTextBox.sendKeys(lname);
	}
	
	public void enterEmailAddressT(String emailid) {
		emailAddressTextBox.sendKeys(emailid);
	}
	
	public void selectRoleByValue(String value) {
	    new Select(roleSelect).selectByValue(value);
	}
	
	public void enterSignupPassword(String password) {
		signUpPasswordTextBox.sendKeys(password);
	}
	
	public void enterConfirmSignupPassword(String password) {
		confirmPasswordTextBox.sendKeys(password);
	}
	
	public void clickSignupButton() {
		signupButton.click();
	}
}
