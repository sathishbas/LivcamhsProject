package com.pageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.testbase.BaseClass;

public class DashBoard extends BasePage{

	public DashBoard(WebDriver driver) {
		super(driver);
}
	@FindBy(xpath = "//h3[@onclick = 'logOut()']")
	WebElement logOutButton;
	
	public boolean clickLogoutButton() {
		try {
			return logOutButton.isDisplayed();
		}
		catch(Exception e) {
			return false;
		}
	}
}
