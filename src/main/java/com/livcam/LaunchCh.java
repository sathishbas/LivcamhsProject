package com.livcam;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchCh {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
//		WebDriverManager.chromedriver().setup();
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("http://uat.liverpool.mediwave.site/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//span[text() ='Login / Sign up']")).click();
		List<WebElement> fieldd = driver.findElements(By.xpath("//form[contains(@class, 'pb')]"));
		for (WebElement field : fieldd) {
			String lis = field.getText();
			System.out.println(lis);
		}
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@inputmode = 'email']")).sendKeys("admin@mindwaveventures.com");
		driver.findElement(By.xpath("//input[@type= 'password']")).sendKeys("Admin#123");
		driver.findElement(By.xpath("//button[@id= 'secondary']")).click();
		Thread.sleep(6000);
		System.out.println("Successfull login to application");
	}



	}

