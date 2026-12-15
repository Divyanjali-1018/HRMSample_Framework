package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.hrm.webDriverUtility.WebDriverUtility;

public class HomePage {
		WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[contains(.,'Admin')]")
	private WebElement adminBtn;
	
	@FindBy(xpath="//a[contains(.,'PIM')]")
	private WebElement pimBtn;
	
	@FindBy(xpath="//a[contains(.,'Leave')]")
	private WebElement leaveBtn;
	
	@FindBy(xpath="//a[contains(.,'Maintenance')]")
	private WebElement maintenanceBtn;
	
	@FindBy(xpath="//a[contains(.,'Dashboard')]")
	private WebElement dashboardBtn;
	
	@FindBy(xpath="//h6[contains(@class,'oxd-topbar-header-breadcrumb-module')]")
	private WebElement dashText;
	
	@FindBy(xpath="//li[@class='oxd-userdropdown']")
	private WebElement profile;
	
	@FindBy(xpath="//a[@role='menuitem' and .='Logout']")
	private WebElement logout;

	public WebElement getAdminBtn() {
		return adminBtn;
	}
	
	public WebElement getDashText() {
		return dashText;
	}

	public WebElement getPimBtn() {
		return pimBtn;
	}

	public WebElement getLeaveBtn() {
		return leaveBtn;
	}

	public WebElement getMaintenanceBtn() {
		return maintenanceBtn;
	}

	public WebElement getDashboardBtn() {
		return dashboardBtn;
	}
	
	public void logout() {
		profile.click();
		WebDriverUtility wu=new WebDriverUtility();
		wu.waitForVisibilityOfElement(driver, logout);
		logout.click();
	}
	
	
}
