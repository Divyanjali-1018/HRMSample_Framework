package com.comcast.hrm.tests.admin;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.comcast.generic.BaseClass.BaseClass;
import com.comcast.hrm.fileUtility.ExcelUtility;
import com.comcast.hrm.pom.AdminPage;
import com.comcast.hrm.pom.HomePage;
import com.comcast.hrm.pom.ReaLpage;
import com.comcast.hrm.webDriverUtility.WebDriverUtility;

public class AdminUserSearchAndFooterWindowTest extends BaseClass {

	@Test(groups="functional")
	public void usersFooterLinks() throws EncryptedDocumentException, IOException {
		WebDriverUtility wu=new WebDriverUtility();
		String parent = driver.getWindowHandle();
		
		//go to admin -> enter username -> search
		ExcelUtility eu=new ExcelUtility();
		String username=eu.getDataFromExcel("UsersFooter", 1, 0);
		HomePage hp=new HomePage(driver);
		hp.getAdminBtn().click();
		AdminPage ap=new AdminPage(driver);
		ap.getUsername().sendKeys(username);
		ap.getSearch().click();

		//check if records are displayed
		WebElement record=ap.getRecord();
		wu.waitForVisibilityOfElement(driver, record);
		System.out.println("Admin Records found");
		
		//take screenshot
		wu.takeScreenshot(driver,"file");
		
		//scroll down
		wu.scrollDownUsingJSE(driver);

		//scroll up
		wu.scrollUpUsingJSE(driver);
		
		//scroll to footer
		wu.scrollIntoView(driver, ap.getFooter());
		
		//click on the link
		wu.clickUsingJSE(driver, ap.getFooterLink());
		
		
		new WebDriverWait(driver, Duration.ofSeconds(20))
		.until(ExpectedConditions.numberOfWindowsToBe(2));
		//switch to new window and take screenshot
		Set<String> windows = driver.getWindowHandles();
		for(String window:windows) {
			if(!window.equals(parent)) {
				driver.switchTo().window(window);
				
				//allow all cookies
				ReaLpage rp=new ReaLpage(driver);
				wu.waitForVisibilityOfElement(driver, rp.getAllowAll());
				rp.getAllowAll().click();
				
				//take screenshot
				wu.takeScreenshot(driver,"file");
				
				//close the new window
				driver.close();
			}
		}
		
		//switch back to parent
		driver.switchTo().window(parent);

	}

}
