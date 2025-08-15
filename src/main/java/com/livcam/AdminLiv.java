package com.livcam;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AdminLiv {
	WebDriver driver;
	@BeforeTest
	public void setUp() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		driver = new ChromeDriver();
		driver.get("http://uat.liverpool.mediwave.site/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		Thread.sleep(4000);
		System.out.println("Browser Launch");
	}
	@Test(priority = 2)
	public void Login() throws InterruptedException, IOException {
		driver.findElement(By.xpath("//span[text() ='Login / Sign up']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@inputmode = 'email']")).sendKeys("admin@mindwaveventures.com");
		driver.findElement(By.xpath("//input[@type= 'password']")).sendKeys("Admin#123");
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshot/img.png");
        FileHandler.copy(src, dest);		
		Thread.sleep(6000);
        driver.findElement(By.xpath("//button[@id= 'secondary']")).click();
		System.out.println("Successfull login to application");
	}

	@Test (priority=3)
	public void clickAction() throws InterruptedException {
		String mainWindowHandle = driver.getWindowHandle(); 
		String uniqueCode = "ON1IMBSZTI1K";
		List<WebElement> codeElements = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr/td[4]"));
		for (WebElement element : codeElements) {
			String code = element.getText();
			if(uniqueCode.equals(element.getText())) {
				driver.findElement(By.xpath("//button[contains(text(),'View')]")).click();
				 Thread.sleep(2000);
				System.out.println("View Button clicked");
				break; 
			}
		}
		Thread.sleep(2000);
		Set<String> allWindowHandles = driver.getWindowHandles();
		for(String Handles: allWindowHandles) {
			if(!Handles.equals(mainWindowHandle)) {
				driver.switchTo().window(Handles);
				break;
			}
		}
		System.out.println("New Window Title:" +driver.getTitle());
		driver.close();
		driver.switchTo().window(mainWindowHandle);
		System.out.println("Main Window Title:" +driver.getTitle());
	}

	@Test(priority = 9)
	public void bookAction() throws InterruptedException {
		String uniqueCode = "HOIIMCOUQBEM";
		boolean found = false;
		List<WebElement> rows = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr"));
		for (int i = 1; i <= rows.size(); i++) {
			String codeXpath = "//table[@role='grid']/tbody/tr[" + i + "]/td[4]";
			WebElement codeElement = driver.findElement(By.xpath(codeXpath));
			String code = codeElement.getText();
			if (uniqueCode.equals(code)) {
				// Book button in the same row
				String bookBtnXpath = "//table[@role='grid']/tbody/tr[" + i + "]//button[contains(text(),'Book')]";
				driver.findElement(By.xpath(bookBtnXpath)).click();
				Thread.sleep(2000);
				System.out.println("Book Button clicked");
				driver.findElement(By.xpath("//label[@for='manualYPasBook']")).click();
				Thread.sleep(2000);
				WebElement bookmb = driver.findElement(By.xpath("//select[@id = 'SelectYPasOrgTypes']"));
				Select dd = new Select(bookmb);
				dd.selectByValue("Alder Hey CAMHS");
				driver.findElement(By.xpath("//textarea[@id = 'yPasAlderHeyNoField']")).sendKeys("1234567");
				driver.findElement(By.xpath("//input[@id = 'yPasDateField']")).sendKeys("04/08/2025");
				Thread.sleep(4000);
				driver.findElement(By.xpath("//button[@id = 'btnSubmitAppointments']")).click();
				System.out.println("Book appointment completed");
				Thread.sleep(2000);
				driver.findElement(By.xpath("//div[@id='deletedSuccess']/div/div/span")).click();
				Thread.sleep(4000);
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Unique code not found in table for booking.");
		}
	}

	@Test(priority = 5)
	public void changeAction() throws InterruptedException {
		String uniqueCode = "RYCIMC2Y9RTT";
		boolean found = false;
		List<WebElement> rows = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr"));
		for (int i = 1; i <= rows.size(); i++) {
			String codeXpath = "//table[@role='grid']/tbody/tr[" + i + "]/td[4]";
			WebElement codeElement = driver.findElement(By.xpath(codeXpath));
			String code = codeElement.getText();
			if (uniqueCode.equals(code)) {
				String changeBtnXpath = "//table[@role='grid']/tbody/tr[" + i + "]//button[contains(text(),'Change Status')]";
				driver.findElement(By.xpath(changeBtnXpath)).click();
				Thread.sleep(2000);
				WebElement statusDropdown = driver.findElement(By.xpath("//select[@id='SelectedProviderStatus']"));
				Select statusSelect = new Select(statusDropdown);
				statusSelect.selectByVisibleText("Accepted - Alder Hey");
				driver.findElement(By.xpath("//button[@id='updateStatus']")).click();
				Thread.sleep(2000);
				System.out.println("Change status completed");
				driver.findElement(By.xpath("//div[@id='statusUpdatedSuccess']/div/div/span")).click();
				Thread.sleep(4000);
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Unique code not found in table for change status.");
		}
	}

	@Test(priority = 6)
	public void sendAction() throws InterruptedException {
		String uniqueCode = "PG4MMBRUX54C";
		boolean found = false;
		List<WebElement> rows = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr"));
		for (int i = 1; i <= rows.size(); i++) {
			String codeXpath = "//table[@role='grid']/tbody/tr[" + i + "]/td[4]";
			WebElement codeElement = driver.findElement(By.xpath(codeXpath));
			String code = codeElement.getText();
			if (uniqueCode.equals(code)) {
				String sendBtnXpath = "//table[@role='grid']/tbody/tr[" + i + "]//button[contains(text(),'Send')]";
				driver.findElement(By.xpath(sendBtnXpath)).click();
				Thread.sleep(2000);
				WebElement providerType = driver.findElement(By.xpath("(//select[@id='SelectedProviderType'])[1]"));
				Select providerTypeSelect = new Select(providerType);
				providerTypeSelect.selectByIndex(1);
				Thread.sleep(1000);
				WebElement provider = driver.findElement(By.xpath("//select[@id='SelectedProvider']"));
				Select providerSelect = new Select(provider);
				providerSelect.selectByIndex(3);
				driver.findElement(By.xpath("//button[@id='sendRef']")).click();
				Thread.sleep(3000);
				System.out.println("Send status completed");
				driver.findElement(By.xpath("//div[@id='mailSentSuccess']/div/div/span")).click();
				Thread.sleep(4000);

				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Unique code not found in table for sending.");
		}
	}

	@Test (priority=7)
	public void actionlog() throws InterruptedException {
		String uniqueCode = "ON1IMBT0N7SG";
		List<WebElement> codeElements = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr/td[4]"));
		for (WebElement element : codeElements) {
			String code = element.getText();
			if(uniqueCode.equals(element.getText())) {
				driver.findElement(By.xpath("//button[contains(text(),'Action Log')]")).click();
				Thread.sleep(20000);
				driver.findElement(By.xpath("//div[@id='actionlogModal']/div/div/div/span")).click();
				System.out.println("Action viewed completed");
				break; 
			} 
			else {
				System.out.println("Invalid action: " + uniqueCode);
			}
		}
	}
}


//@Test (priority=4)
//	public void bookAction() throws InterruptedException {
//		String uniqueCode = "ON1IMBT0N7SG";
//		List<WebElement> codeElements = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr/td[4]"));
//		for (WebElement element : codeElements) {
//			String code = element.getText();
//			if(uniqueCode.equals(element.getText())) {
//				driver.findElement(By.xpath("//button[contains(text(),'Book')]")).click();
//				Thread.sleep(2000);
//				System.out.println("Book Button clicked");		
//				Thread.sleep(2000);
//				driver.findElement(By.xpath("//label[@for='manualYPasBook']")).click();
//				Thread.sleep(2000);
//				WebElement bookmb = driver.findElement(By.xpath("//select[@id = 'SelectYPasOrgTypes']"));
//				Select dd = new Select(bookmb);
//				dd.selectByValue("Alder Hey CAMHS");
//				driver.findElement(By.xpath("//textarea[@id = 'yPasAlderHeyNoField']")).sendKeys("1234567");
//				driver.findElement(By.xpath("//input[@id = 'yPasDateField']")).sendKeys("04/08/2025");
//				driver.findElement(By.xpath("//button[@id = 'btnSubmitAppointments']")).click();
//				Thread.sleep(2000);
//				System.out.println("Book appointment completed");
//				driver.findElement(By.xpath("//div[@id='deletedSuccess']/div/div/span")).click();
//				Thread.sleep(4000);
//			} 
//		}
//	}

//	@Test (priority=5)
//	public void changeAction() throws InterruptedException {         
//		String uniqueCode = "ON1IMBT0N7SG";
//		List<WebElement> codeElements = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr/td[4]"));
//		for (WebElement element : codeElements) {
//			String code = element.getText();
//			if(uniqueCode.equals(element.getText())) {
//				driver.findElement(By.xpath("//button[contains(text(),'Change Status')]")).click();
//				System.out.println(" change just checking");
//				Thread.sleep(2000);
//				WebElement ele = driver.findElement(By.xpath("//select[@id='SelectedProviderStatus']"));
//				Select dd = new Select(ele);
//				Thread.sleep(2000);
//				dd.selectByVisibleText("Accepted - Alder Hey");
//				driver.findElement(By.xpath("//button[@id = 'updateStatus']")).click();
//				Thread.sleep(2000);
//				System.out.println("Change status completed");
//				driver.findElement(By.xpath("//div[@id='statusUpdatedSuccess']/div/div/span")).click();
//				Thread.sleep(5000);
//			} 
//		}
//	}
//
//	@Test (priority=6)
//	public void sendAction() throws InterruptedException {
//		String uniqueCode = "ON1IMBT0N7SG";
//		List<WebElement> codeElements = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr/td[4]"));
//		for (WebElement element : codeElements) {
//			String code = element.getText();
//			if(uniqueCode.equals(element.getText())) {
//				driver.findElement(By.xpath("//button[contains(text(),'Send')]")).click();
//				System.out.println(" send just checking");
//				WebElement sendlist = driver.findElement(By.xpath("(//select[@id='SelectedProviderType'])[1]"));
//				Select dd = new Select(sendlist);
//				dd.selectByIndex(1);
//				Thread.sleep(2000);
//				WebElement sendlist2 = driver.findElement(By.xpath("//select[@id='SelectedProvider']"));
//				Select dd1 = new Select(sendlist2);
//				dd1.selectByIndex(3);
//				driver.findElement(By.xpath("//button[@id='sendRef']")).click();
//				Thread.sleep(3000);
//				System.out.println("send status completed");
//				driver.findElement(By.xpath("//div[@id='mailSentSuccess']/div/div/span")).click();
//				Thread.sleep(5000);
//			}
//		}
//	}