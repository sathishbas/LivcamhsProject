package com.testcases;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import com.pageObjectModel.HomePage;
import com.pageObjectModel.SignupPage;
import com.testbase.BaseClass;

public class TC002_SignupTest extends BaseClass{
	

	@Test
	public void login() throws InterruptedException {
		String firstName = randomAlphabetic();
	    String lastName = randomAlphabetic();
	    String email = randomAlphaNumeric() + "@gmail.com";
	    String password = randomPassword();
	    
		HomePage homepage = new HomePage(driver);
		homepage.clickloginButton();
		SignupPage signuppage = new SignupPage(driver);
		signuppage.clickCreateNewAccount();
		Thread.sleep(3000);

		signuppage.enterFirstName(firstName);
		signuppage.enterLastName(lastName);
		Thread.sleep(3000);
		signuppage.enterEmailAddressT(email);
		System.out.println("Email: " + email);
		signuppage.selectRoleByValue("child");
		signuppage.enterSignupPassword(password);
		signuppage.enterConfirmSignupPassword(password);
	    System.out.println("Password: " + password);
		signuppage.clickSignupButton();
//		String currentUrl = driver.getCurrentUrl();
//		assertEquals(currentUrl, "https://uat.liverpool.mediwave.site/users/signup-verify");
	}
}
