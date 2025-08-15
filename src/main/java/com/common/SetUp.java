package com.common;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SetUp {
	//public static WebDriver driver;
	 protected static WebDriver driver;
	 
	@BeforeMethod
    public static WebDriver setup() throws InterruptedException {
	//	System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
	    WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		//driver.get("http://uat.liverpool.mediwave.site/");
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(4000);
		return driver;


	}

	@AfterMethod
	public void closeBrowser() throws InterruptedException{
		Thread.sleep(2000);
		driver.close();
	}

//	public static WebDriver getDriver(ChromeOptions options,WebDriver driver) {
//		driver=new ChromeDriver(options);
//		return driver;
//	}

}
