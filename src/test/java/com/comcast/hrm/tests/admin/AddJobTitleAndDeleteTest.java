package com.comcast.hrm.tests.admin;

import java.io.IOException;
//import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.comcast.generic.BaseClass.BaseClass;
import com.comcast.hrm.fileUtility.ExcelUtility;
import com.comcast.hrm.pom.AdminPage;
import com.comcast.hrm.pom.HomePage;
import com.comcast.hrm.pom.JobTitlePage;
import com.comcast.hrm.webDriverUtility.JavaUtility;
import com.comcast.hrm.webDriverUtility.WebDriverUtility;

public class AddJobTitleAndDeleteTest extends BaseClass{

	
		@Test(groups="functional")
		public void addJobTitleDelete() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		
		ExcelUtility eu=new ExcelUtility(); 
		String JobTitle=eu.getDataFromExcel("JobTitle", 1, 0);
		String JobDescription=eu.getDataFromExcel("JobTitle", 1, 1);
		
		JavaUtility ju=new JavaUtility();
		int rand=ju.getRandomNumber();
		//navigate to admin->job->job titles
		hp.getAdminBtn().click();
		AdminPage ap=new AdminPage(driver);
		ap.getJob().click();
		ap.getJobTitles().click();
		ap.getAdd().click();
		
		//-> add a job title
		JobTitlePage jot=new JobTitlePage(driver);
		jot.getJobTitletextFeild().sendKeys(JobTitle+rand);
		
		//add a job description
		jot.getJobDescriptionField().sendKeys(JobDescription);
		jot.getSaveBtn().click();
		
		//display the msg
		WebDriverUtility wu=new WebDriverUtility();
		
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement msg=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]"));
		wu.waitForVisibilityOfElement(driver, msg);
		System.out.println(msg.getText());
		
		//find the job title and delete it 
		jot.getDeleteIcon(JobTitle+rand).click();
		wu.waitForElementToBeClickable(driver, jot.getConfirmDelete());
//		wait.until(ExpectedConditions.elementToBeClickable(jot.getConfirmDelete()));
		jot.getConfirmDelete().click();
		
		//display the msg
		WebElement msg2 = driver.findElement(By.xpath("//p[contains(@class,'toast-message')]"));
		wu.waitForVisibilityOfElement(driver,msg2);
//		String result = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[contains(@class,'toast-message')]"))).getText();
		System.out.println(msg2.getText());
	}

}
