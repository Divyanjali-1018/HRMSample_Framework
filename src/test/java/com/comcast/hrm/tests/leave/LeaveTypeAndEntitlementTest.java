package com.comcast.hrm.tests.leave;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.generic.BaseClass.BaseClass;
import com.comcast.hrm.RetryListener.RetryAnalyserImp;
import com.comcast.hrm.fileUtility.ExcelUtility;
import com.comcast.hrm.pom.EntilementsPage;
import com.comcast.hrm.pom.HomePage;
import com.comcast.hrm.pom.LeavePage;
import com.comcast.hrm.pom.LeaveTypePage;
import com.comcast.hrm.pom.PIMPage;
import com.comcast.hrm.pom.PersonalDetailsPage;
import com.comcast.hrm.webDriverUtility.JavaUtility;
import com.comcast.hrm.webDriverUtility.WebDriverUtility;

public class LeaveTypeAndEntitlementTest extends BaseClass{
	
	@Test(groups="integration", retryAnalyzer=RetryAnalyserImp.class)
	public void addLeaveNEntitlement() throws EncryptedDocumentException, IOException, InterruptedException {
		//Go to PIM -> add employee
		HomePage hp=new HomePage(driver);
		hp.getPimBtn().click();
		PIMPage pim=new PIMPage(driver);
		pim.getAddEmployeeBtn().click();
		WebDriverUtility wu=new WebDriverUtility();
		ExcelUtility eu=new ExcelUtility();
		String firstname = eu.getDataFromExcel("LeaveEntitlement", 1, 0);
		String lastname=eu.getDataFromExcel("LeaveEntitlement", 1, 1);
		String empID=eu.getDataFromExcel("LeaveEntitlement", 1, 2);
		JavaUtility ju=new JavaUtility(); 
		int number=	ju.getRandomNumber();
		
		//add the new employee
		pim.getEmpFirstname().sendKeys(firstname);
		pim.getEmpLastname().sendKeys(lastname+number);
		pim.getEmpID().sendKeys(empID);
		wu.waitForLoaderToDisappear(driver, By.className("oxd-form-loader"));
		pim.getSaveBtn().click();
		
		//display the msg
		String msg=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]")).getText();
		System.out.println(msg);
		
		PersonalDetailsPage pd=new PersonalDetailsPage(driver);
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(pd.getDetailsText().getText(), "Personal Details","Personal details page not displayed");
		
		//Go to Leave ->configure -> Leave Types ->add
		WebElement leave=hp.getLeaveBtn();
		wu.waitForVisibilityOfElement(driver, leave);
		leave.click();
		LeavePage lp1=new LeavePage(driver);
		lp1.getConfigureBtn().click();
		lp1.getLeaveTypeBtn().click();
		LeaveTypePage ltp=new LeaveTypePage(driver);
		ltp.getAddBtn().click();
		
		String leavetype=eu.getDataFromExcel("LeaveEntitlement", 1, 3);
		int num=ju.getRandomNumber();
		
		ltp.getAddLeaveTypeField().sendKeys(leavetype+num);
		ltp.getSave().click();
		
		//find the leave type in the list
		WebElement leavetypefind=ltp.findLeaveType(leavetype, num);
		wu.waitForVisibilityOfElement(driver, leavetypefind);
		String leavetypefindString=leavetypefind.getText();
		System.out.println(leavetypefindString);
		Assert.assertEquals(leavetypefindString, leavetype+num,"Leave type not found");
			
		//if leave type is added, Go to entitlement -> add entitlements 
		lp1.getEntitlementBtn().click();
		lp1.getAddEntitlementBtn().click();

		// add entitlement	    
		Actions action=new Actions(driver);
		EntilementsPage ep=new EntilementsPage(driver);
		
		//enter emp name
		ep.getEmpName().sendKeys(firstname+" "+lastname+number);
		Thread.sleep(5000);
		action.sendKeys(Keys.ARROW_DOWN).perform();
		action.sendKeys(Keys.ENTER).perform();
			
		//select leave type
		ep.getLeaveType().click();
		ep.selectLeaveTypeFromListbox(leavetype, num).click();
		
		//select entitlement
		String entitlement=eu.getDataFromExcel("LeaveEntitlement", 1, 4);
		ep.getEntitlementTextField().sendKeys(entitlement);
		ep.getSave().click();
		ep.getConfirm().click();
			
		//display the msg
		WebElement msg2=driver.findElement(By.xpath("//p[contains(@class,'toast-message')]"));
		wu.waitForVisibilityOfElement(driver, msg2);
		System.out.println("Entitlement saving status: "+msg2.getText());
		Assert.assertEquals(msg2.getText(), "Successfully Saved","Entitlement not saved successfully");
		sa.assertAll();
	}
}


