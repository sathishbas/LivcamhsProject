package com.pages;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.common.SetUp;

public class AdminDashboard extends SetUp {

	public AdminDashboard() {
		PageFactory.initElements(driver, this);
	}

	//String code = "PG4MMBRUX54C";
	//String[] actionbutons = {"view"};	

	@Test
	public void Login() throws InterruptedException, IOException {
		driver.findElement(By.xpath("//span[text() ='Login / Sign up']")).click();
		//Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@inputmode = 'email']")).sendKeys("admin@mindwaveventures.com");
		driver.findElement(By.xpath("//input[@type= 'password']")).sendKeys("Admin#123");

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshot/img.png");
		FileHandler.copy(src, dest);


		driver.findElement(By.xpath("//button[@id= 'secondary']")).click();
		//Thread.sleep(6000);
		System.out.println("Successfull login to application");
	}
	@Test(priority = 2)	
	public void bookAction() throws InterruptedException, IOException {
		String uniqueCode = "HOIIMCOUQBEM";
		boolean found = false;
		List<WebElement> rows = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr"));
		for (int i = 1; i <= rows.size(); i++) {
			// Re-locate element inside the loop
			String codeXpath = "//table[@role='grid']/tbody/tr[" + i + "]/td[4]";
			WebElement codeElement = driver.findElement(By.xpath(codeXpath));
			String code = codeElement.getText();
			if (uniqueCode.equals(code)) {
				// Book button in the same row
				String bookBtnXpath = "//table[@role='grid']/tbody/tr[" + i + "]//button[contains(text(),'Book')]";
				driver.findElement(By.xpath(bookBtnXpath)).click();
				//				Thread.sleep(2000);
//
//				// implicitly wait
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//				// Explicit wait
//				WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(10));
//				waits.until(ExpectedConditions.elementToBeClickable(By.xpath("")));
//
//				// Fluent wait
//
//				Wait<WebDriver> waits1 = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(5)).ignoring(NoSuchElementException.class);
//				waits1.until(ExpectedConditions.elementToBeSelected(By.xpath("")));

//				JavascriptExecutor js = (JavascriptExecutor)driver;
//				js.executeScript("window.scroll(0,1500)","");
//				
//				File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//				File des = new File("./ss/img.png");
//				FileHandler.copy(src, des);
				
				
				

				System.out.println("Book Button clicked");
				driver.findElement(By.xpath("//label[@for='manualYPasBook']")).click();
				//				Thread.sleep(2000);
				WebElement bookmb = driver.findElement(By.xpath("//select[@id = 'SelectYPasOrgTypes']"));
				Select dd = new Select(bookmb);
				dd.selectByValue("Alder Hey CAMHS");
				driver.findElement(By.xpath("//textarea[@id = 'yPasAlderHeyNoField']")).sendKeys("1234567");
				driver.findElement(By.xpath("//input[@id = 'yPasDateField']")).sendKeys("04/08/2025");
				//				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[@id = 'btnSubmitAppointments']")).click();
				System.out.println("Book appointment completed");
				//				Thread.sleep(5000);
				driver.findElement(By.xpath("//div[@id='deletedSuccess']/div/div/span")).click();
				//				Thread.sleep(4000);
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Unique code not found in table for booking.");
		}
	}

	public void changeAction() throws InterruptedException {

		//scroll down
		//		JavascriptExecutor js = (JavascriptExecutor) driver;
		//		js.executeScript("window.scroll(0,1500)", "");

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scroll(0,1500)", "");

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
				//				Thread.sleep(2000);
				WebElement statusDropdown = driver.findElement(By.xpath("//select[@id='SelectedProviderStatus']"));
				Select statusSelect = new Select(statusDropdown);
				statusSelect.selectByVisibleText("Accepted - Alder Hey");
				driver.findElement(By.xpath("//button[@id='updateStatus']")).click();
				//				Thread.sleep(2000);
				System.out.println("Change status completed");
				driver.findElement(By.xpath("//div[@id='statusUpdatedSuccess']/div/div/span")).click();
				//				Thread.sleep(4000);
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Unique code not found in table for change status.");
		}
	}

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
				//				Thread.sleep(2000);
				WebElement providerType = driver.findElement(By.xpath("(//select[@id='SelectedProviderType'])[1]"));
				Select providerTypeSelect = new Select(providerType);
				providerTypeSelect.selectByIndex(1);
				//				Thread.sleep(1000);
				WebElement provider = driver.findElement(By.xpath("//select[@id='SelectedProvider']"));
				Select providerSelect = new Select(provider);
				providerSelect.selectByIndex(3);
				driver.findElement(By.xpath("//button[@id='sendRef']")).click();
				//				Thread.sleep(3000);
				System.out.println("Send status completed");
				driver.findElement(By.xpath("//div[@id='mailSentSuccess']/div/div/span")).click();
				//				Thread.sleep(4000);

				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Unique code not found in table for sending.");
		}
	}

	public void actionlog() throws InterruptedException {
		String uniqueCode = "ON1IMBT0N7SG";
		List<WebElement> codeElements = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr/td[4]"));
		for (WebElement element : codeElements) {
			String code = element.getText();
			if(uniqueCode.equals(element.getText())) {
				driver.findElement(By.xpath("//button[contains(text(),'Action Log')]")).click();
				//				Thread.sleep(20000);
				driver.findElement(By.xpath("//div[@id='actionlogModal']/div/div/div/span")).click();
				System.out.println("Action viewed completed");
				break; 
			} 
			else {
				System.out.println("Invalid action: " + uniqueCode);
			}
		}
	}
	public void clickAction() throws InterruptedException {
		String mainWindowHandle = driver.getWindowHandle(); 
		String uniqueCode = "ON1IMBSZTI1K";
		List<WebElement> codeElements = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr/td[4]"));
		for (WebElement element : codeElements) {
			String code = element.getText();
			if(uniqueCode.equals(element.getText())) {
				driver.findElement(By.xpath("//button[contains(text(),'View')]")).click();
				// Thread.sleep(2000);
				System.out.println("View Button clicked");
				break; 
			}
		}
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
}




//public AdminDashboard rowSize() throws InterruptedException {
//Thread.sleep(2000);
//List<WebElement> eleRows = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr"));
//System.out.println("No of rows = "+ eleRows.size());
//return new AdminDashboard();
//}
//
//public AdminDashboard columnSize() throws InterruptedException {
//Thread.sleep(2000);
//List<WebElement> eleColumns = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr[1]/td"));
//System.out.println("No of columns = "+ eleColumns.size());
//return new AdminDashboard();
//}
//
//
//public AdminDashboard actionButtons() throws InterruptedException {
//Thread.sleep(2000);
//List<WebElement> action = driver.findElements(By.xpath("//table[@role='grid']/tbody/tr/td[10]"));
//return new AdminDashboard();
//}

//	public AdminDashboard codeNumber() throws InterruptedException {
//		for (int i = 1; i < eleRows.size(); i++) {
//			WebElement uniquecode = eleRows.get(i).findElement(By.xpath("./td[4]"));
//			System.out.println("Row " + i + " Unique Code: " + uniquecode.getText());
//
//			Thread.sleep(2000);
//			if (code.equals(uniquecode.getText())) {
//				List<WebElement> buttons = eleRows.get(i).findElements(By.xpath("//table[@role='grid']/tbody/tr/td[10]//button"));
//
//				return new AdminDashboard();
//			}
//
//
//	}

