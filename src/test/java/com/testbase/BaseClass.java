package com.testbase;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public WebDriver driver;
	public Properties p;

	@BeforeClass
	@Parameters({"browser"})  
	public void setup(String br) throws Exception   {

		FileReader file = new FileReader(".//src//main//resources//config.properties");
		p = new Properties();
		p.load(file);

		switch(br.toLowerCase()) {
		case "chrome": driver = new ChromeDriver(); break;
		case "edge": driver = new EdgeDriver(); break;
		case "firefox": driver = new FirefoxDriver(); break;
		default: System.out.println("No browser launched"); return;
		}
		driver.manage().deleteAllCookies();
		implicitwait(10);
		driver.get(p.getProperty("UATurl"));
		driver.manage().window().maximize();
	}
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	public void implicitwait(int waitTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitTime));

	}
	public String randomAlphabetic() {
		return RandomStringUtils.randomAlphabetic(5);		
	}
	public String randomAlphaNumeric() {
		return RandomStringUtils.randomAlphabetic(5)+RandomStringUtils.randomNumeric(3);		
	}

	public String randomPassword() {
		return RandomStringUtils.randomAlphabetic(5)+RandomStringUtils.randomNumeric(3)+"@";		
	}

}
