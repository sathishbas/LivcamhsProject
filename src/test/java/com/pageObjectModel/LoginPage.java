package com.pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath = "//input[@id='loginEmail']")
	WebElement emailAddressTextBox;
	
	@FindBy(xpath = "//input[@id='loginPassword']")
	WebElement loginPasswordTextBox;
	
	@FindBy(xpath = "//button[@id='secondary']")
	WebElement loginButton;
	
	public void enterEmailAddressT(String emailid) {
		emailAddressTextBox.sendKeys(emailid);
	}
	
	public void enterLoginPassword(String password) {
		loginPasswordTextBox.sendKeys(password);
	}
	
	public void clickLoginButton() {
		loginButton.click();
	}
}
