package com.livcam;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FlipKart {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("WebDriver.chrome.driver", "./driver/chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/communication-preferences/push?t=all");
		Thread.sleep(3000);

		WebElement ele = driver.findElement(By.xpath("//span[.='Men']"));
//Mouse hover
		Actions act = new Actions(driver);
		act.moveToElement(ele).perform();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[.='Formal Shirts']")).click();
		String tit = driver.getTitle();
		boolean assertion = tit.equals("Push Store Online - Buy Push Online at Best Price in India | Flipkart.com");
		System.out.println(assertion);
		
		driver.get("https://www.play.letcode.in/contextmenu");
		

		
		
		
		
	}

}
