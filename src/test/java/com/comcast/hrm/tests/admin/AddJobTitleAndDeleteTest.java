package com.comcast.hrm.tests.admin;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.comcast.generic.BaseClass.BaseClass;
import com.comcast.hrm.fileUtility.ExcelUtility;
import com.comcast.hrm.pom.AdminPage;
import com.comcast.hrm.pom.HomePage;
import com.comcast.hrm.pom.JobTitlePage;
import com.comcast.hrm.webDriverUtility.WebDriverUtility;

public class AddJobTitleAndDeleteTest extends BaseClass{

	
		@Test(groups="functional")
		public void addJobTitleDelete() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		
		ExcelUtility eu=new ExcelUtility(); 
		String JobTitle=eu.getDataFromExcel("JobTitle", 1, 0);
		String JobDescription=eu.getDataFromExcel("JobTitle", 1, 1);
		
		
		//navigate to admin->job->job titles
		hp.getAdminBtn().click();
		AdminPage ap=new AdminPage(driver);
		ap.getJob().click();
		ap.getJobTitles().click();
		ap.getAdd().click();
		
		//-> add a job title
		JobTitlePage jot=new JobTitlePage(driver);
		jot.getJobTitletextFeild().sendKeys(JobTitle);
		
		//add a job description
		jot.getJobDescriptionField().sendKeys(JobDescription);
		jot.getSaveBtn().click();
		
		//display the msg
		WebDriverUtility wu=new WebDriverUtility();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		String msg=wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[contains(@class,'toast-message')]"))).getText();
		wu.waitForVisibilityOfElement(driver, null);
		System.out.println(msg);
		
		//find the job title and delete it 
		jot.getDeleteIcon(JobTitle).click();
		wait.until(ExpectedConditions.elementToBeClickable(jot.getConfirmDelete()));
		jot.getConfirmDelete().click();
		
		//display the msg
		String result = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[contains(@class,'toast-message')]"))).getText();
		System.out.println(result);
	}

}
