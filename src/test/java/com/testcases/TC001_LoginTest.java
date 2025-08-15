package com.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pageObjectModel.DashBoard;
import com.pageObjectModel.HomePage;
import com.pageObjectModel.LoginPage;
import com.testbase.BaseClass;

public class TC001_LoginTest extends BaseClass{

	//@Test(dataProvider = "login", dataProviderClass = com.utilities.DataProviderUtils.class)
	@Test
	//	public void login(String username, String password) {
	public void login(){

		HomePage homepage = new HomePage(driver);
		homepage.clickloginButton();
		LoginPage loginpage = new LoginPage(driver);
		implicitwait(10);
		//		loginpage.enterEmailAddressT(username);
		//		loginpage.enterLoginPassword(password);
		loginpage.enterEmailAddressT(p.getProperty("Username"));
		loginpage.enterLoginPassword(p.getProperty("Password"));
		implicitwait(10);
		loginpage.clickLoginButton();
		
		DashBoard dashboard = new DashBoard(driver);
		Assert.assertTrue(dashboard.clickLogoutButton());
	}
}
