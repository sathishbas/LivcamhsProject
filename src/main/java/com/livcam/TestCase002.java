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
import org.testng.annotations.Test;

import com.common.SetUp;

public class TestCase002 {
  
  @Test(description = "This will handle the dropdown"
		  ,groups = {"sampleTest"})
  public void dropdown() throws InterruptedException {
	  WebDriver driver = SetUp.setup();
		
		driver.get("https://artoftesting.com/samplesiteforselenium");
		System.out.println("entered into dropdown()");
		WebElement ele=	driver.findElement(By.xpath("//select[@id='testingDropdown']"));
		
		Select dd=new Select(ele);
		
		Thread.sleep(4000);
		
		//dd.selectByIndex(2);//by using index
		//dd.selectByValue("Performance");//by using value attribute
		dd.selectByVisibleText("Database Testing");//by using text
		
		Thread.sleep(2000);
		driver.close();
  }
  
//  @Test(description = "This will handle the windows")
//  public void windows() throws InterruptedException {
//	  WebDriver driver = SetUp.setup();
//		System.out.println("entered into windows()");
//	  driver.get("https://www.leafground.com/window.xhtml");
//		driver.findElement(By.xpath("//span[text()='Open Multiple']")).click();
//		
//		String parent = driver.getWindowHandle();
//		
//		Set<String> windowHandles = driver.getWindowHandles();
//		
//		System.out.println("Current window "+parent);
//		
//		Thread.sleep(2000);
//		for(String res:windowHandles) {
//			if(!parent.equals(res)) {
//				WebDriver tempDriver = driver.switchTo().window(res);
//				System.out.println(tempDriver.getTitle());
//				tempDriver.close();
//				Thread.sleep(2000);
//			}
//		}
//		
//		driver.switchTo().window(parent);
//  }
  
  
}
