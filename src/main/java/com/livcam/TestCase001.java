package com.livcam;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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

public class TestCase001 {
    @Parameters("browser")
  @Test(description = "This will handle the alert"
		  ,groups = {"sampleTest"})
  public void alert() throws InterruptedException {

		WebDriver driver = SetUp.setup();
		System.out.println("entered into alert()");
		driver.get("https://artoftesting.com/samplesiteforselenium");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@onclick='generateConfirmBox()']")).click();
		
		Thread.sleep(3000);
		org.openqa.selenium.Alert alert = driver.switchTo().alert();
		
		System.out.println(alert.getText());//get the alert text
		
		//alert.accept();//ok button
		alert.dismiss();//cancel button
		
		Thread.sleep(3000);
		
		driver.close();
  }
  
 
  
  @Test(description = "This will handle the webdtable")
  public void webtable() throws InterruptedException {
	  WebDriver driver = SetUp.setup();
		
		driver.get("https://www.leafground.com/table.xhtml");
		System.out.println("entered into webtable()");
		
		
		//to get the all columns size
		List<WebElement> eleColumns=	driver.findElements(By.xpath("//table[@role='grid']/tbody/tr[1]/td"));
		System.out.println("No of columns = "+eleColumns.size());
		
		//to get the all rows size
		List<WebElement> eleRows=	driver.findElements(By.xpath("//table[@role='grid']/tbody/tr"));
		System.out.println("No of rows = "+eleRows.size());
		
		//to get the names by given country
		String country="Italy";
		List<WebElement> countries=	driver.findElements(By.xpath("//table[@role='grid']/tbody/tr/td[2]"));
		
		for(int i=0;i<countries.size();i++) {
			if(country.equals(countries.get(i).getText())) {
				int position=i+1;
				System.out.println("The names of given country "+country+" = "+
						driver.findElement(By.xpath("//table[@role='grid']/tbody/tr["+position+"]/td[1]")).getText());
			}
		}
		
		//Thread.sleep(2000);
		driver.close();
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("@BeforeMethod");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("@AfterMethod");
  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("@BeforeClass");
  }

  @AfterClass
  public void afterClass() {
	  System.out.println("@AfterClass");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("@BeforeTest");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("@AfterTest");
  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("@BeforeSuite");
  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("@AfterSuite");
  }

}
