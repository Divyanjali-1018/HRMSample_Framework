package com.comcast.hrm.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EntilementsPage {
		WebDriver driver;
		public EntilementsPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath="//label[contains(@class,'field-required') and .='Employee Name']//ancestor::div[contains(@class,'grid-item--gutters')]//input")
		private WebElement empName;
		
		@FindBy(xpath="//label[contains(@class,'field-required') and .='Leave Type']//ancestor::div[contains(@class,'grid-item--gutters')]//div[@class='oxd-select-text--after']")
		private WebElement leaveType;
		
		@FindBy(xpath="//div[@class='oxd-select-dropdown --positon-bottom']")
		private WebElement leaveTypeListBox;
		
		@FindBy(xpath="//label[contains(@class,'field-required') and .='Entitlement']//ancestor::div[contains(@class,'grid-item--gutters')]//input")
		private WebElement entitlementTextField;
		
		@FindBy(xpath="//button[contains(@type,'submit') and .=' Save ']")
		private WebElement save;
		
		@FindBy(xpath="//p[contains(@class,'text--card-title') and .='Updating Entitlement']//ancestor::div[@role='document']//button[contains(.,' Confirm ')]")
		private WebElement confirm;
		
		public WebElement getEmpName() {
			return empName;
		}

		public WebElement getLeaveType() {
			return leaveType;
		}

		public WebElement getLeaveTypeListBox() {
			return leaveTypeListBox;
		}

		public WebElement getEntitlementTextField() {
			return entitlementTextField;
		}

		public WebElement getSave() {
			return save;
		}

		public WebElement getConfirm() {
			return confirm;
		}

		public WebElement selectLeaveTypeFromListbox(String leave, int num) {
			return driver.findElement(By.xpath("//div[contains(@class,'oxd-select-option') and contains(.,'"+leave+num+"')]"));		
		}
}
