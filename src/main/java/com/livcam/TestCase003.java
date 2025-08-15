package com.livcam;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.common.SetUp;

public class TestCase003 {
  
	//@Parameters({"city"})
  @Test(description = "This will handle the textbox")
  public void textbox(String city) throws InterruptedException {
	  WebDriver driver = SetUp.setup();
		
		driver.get("https://www.leafground.com/input.xhtml");
		System.out.println("entered into textbox()");
		WebElement ele=	driver.findElement(By.xpath("//input[@value='Chennai']"));
		ele.clear();
		ele.sendKeys(city);
		
		
  }
  
  
}
