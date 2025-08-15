package com.livcam;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.common.SetUp;
import com.pages.AdminDashboard;
import com.pages.AdminLoginFlow;

public class AdminTest extends SetUp {

    AdminDashboard dashboard;

//    @BeforeMethod
//    public void launchBrowser() throws Exception {
//        setup();  // This initializes the static 'driver'
//        //dashboard = new AdminDashboard();  // Create page object AFTER driver is initialized
//        AdminLoginFlow login = new AdminLoginFlow();
//        dashboard = login
//                .clickLogin()
//                .enterUsername()
//                .enterPassword()
//                .submitButton();
//    }
    
    @BeforeMethod
    public void launchBrowser() {
        try {
            setup();
            AdminLoginFlow login = new AdminLoginFlow();
            dashboard = login
                    .clickLogin()
                    .enterUsername()
                    .enterPassword()
                    .submitButton();
        } catch (Exception e) {
            System.out.println("ERROR in @BeforeMethod: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Setup failed in AdminTest", e);
        }
    }

    @Test
    public void AdminDashboardTests() throws Exception {
       // dashboard.Login();
        dashboard.bookAction();
        dashboard.changeAction();
        dashboard.sendAction();
        dashboard.actionlog();
        dashboard.clickAction();

    }
    @AfterMethod
    public void tearDown() throws Exception {
        closeBrowser();  // Close browser
    }
}
