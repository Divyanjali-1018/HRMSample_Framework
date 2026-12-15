package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePage {
	WebDriver driver;
	public LeavePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//nav[@class='oxd-topbar-body-nav']//li[.='Entitlements ']")
	private WebElement entitlementBtn;
	
	@FindBy(xpath="//a[@class='oxd-topbar-body-nav-tab-link' and contains(.,'Add Entitlements')]")
	private WebElement addEntitlementBtn;
	
	@FindBy(xpath="//nav[@class='oxd-topbar-body-nav']//li[.='Configure ']")
	private WebElement configureBtn;
	
	public WebElement getEntitlementBtn() {
		return entitlementBtn;
	}

	public WebElement getAddEntitlementBtn() {
		return addEntitlementBtn;
	}

	public WebElement getConfigureBtn() {
		return configureBtn;
	}

	public WebElement getLeaveTypeBtn() {
		return leaveTypeBtn;
	}

	@FindBy(xpath="//a[@class='oxd-topbar-body-nav-tab-link' and contains(.,'Leave Types')]")
	private WebElement leaveTypeBtn;
}
