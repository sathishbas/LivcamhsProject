package com.pages;

import com.common.SetUp;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;


public class AdminLoginFlow extends SetUp{
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	public AdminLoginFlow() {
		PageFactory.initElements(driver, this);
	}
	public AdminLoginFlow clickLogin() throws InterruptedException {
		driver.findElement(By.xpath("//span[text() ='Login / Sign up']")).click();
		return new AdminLoginFlow();
	}
	public AdminLoginFlow enterUsername() throws InterruptedException {
		driver.findElement(By.xpath("//input[@inputmode = 'email']")).sendKeys("admin@mindwaveventures.com");
		return new AdminLoginFlow();
	}
	public AdminLoginFlow enterPassword() throws InterruptedException {
		driver.findElement(By.xpath("//input[@type= 'password']")).sendKeys("Admin#123");
		return new AdminLoginFlow();
	}
	public AdminDashboard submitButton() throws InterruptedException {
		driver.findElement(By.xpath("//button[@id= 'secondary']")).click();
		Thread.sleep(6000);
		//System.out.println("Successfull login to application");
		return new AdminDashboard();
	}
	
}
