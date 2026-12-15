package com.comcast.hrm.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeaveTypePage {
	
	WebDriver driver;
	public LeaveTypePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[contains(@class,'oxd-button--secondary') and .=' Add ']")
	private WebElement addBtn;
	
	@FindBy(xpath="//label[contains(@class,'field-required')]//ancestor::div[@class='oxd-form-row']//input")
	private WebElement addLeaveTypeField;
	
	@FindBy(xpath="//button[contains(@type,'submit') and .=' Save ']")
	private WebElement save;
	
	public WebElement getAddBtn() {
		return addBtn;
	}

	public WebElement getAddLeaveTypeField() {
		return addLeaveTypeField;
	}

	public WebElement getSave() {
		return save;
	}

	public WebElement findLeaveType(String leave,int num) {
		
//		return driver.findElement(By.xpath("//div[contains(@class,'oxd-padding-cell')][2]//div[.='"+leave+num+"']"));
		return driver.findElement(By.xpath("//div[contains(@class,'oxd-table-card') and contains(.,'"+leave+num+"')]"));
	}
	
	
	
}
