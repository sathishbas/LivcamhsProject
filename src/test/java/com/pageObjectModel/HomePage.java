package com.pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);

	}
	@FindBy(xpath = "//span[contains(text(), 'Login / Sign up')]")
	WebElement loginsigupButton;
	public void clickloginButton() {
		loginsigupButton.click();
	}

}
