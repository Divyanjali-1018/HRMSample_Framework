package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddUserPage {
	WebDriver driver;
	public AddUserPage(WebDriver driver) {
		this.driver=driver;	
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[contains(@class,'oxd-grid-item--gutters') and contains(.,'User Role')]//div[@class='oxd-select-text-input' and .='-- Select --']")
	private WebElement userRole;
	
	@FindBy(xpath="//div[contains(@class,'oxd-grid-item--gutters') and contains(.,'Status')]//div[@class='oxd-select-text oxd-select-text--active']")
	private WebElement status;
	
	@FindBy(xpath="//div[contains(@class,'oxd-grid-item--gutters') and contains(.,'Employee Name')]//input")
	private WebElement empName;
	
	@FindBy(xpath="//div[contains(@class,'oxd-grid-item--gutters') and contains(.,'Username')]//input")
	private WebElement username;
	
	@FindBy(xpath="//label[.='Password']/ancestor::div[contains(@class,'oxd-input-field-bottom-space')]//input")
	private WebElement password;
	
	@FindBy(xpath="//label[.='Confirm Password']/ancestor::div[contains(@class,'oxd-input-field-bottom-space')]//input")
	private WebElement confirmPassword;
	
	@FindBy(xpath="//button[@type='submit' and .=' Save ']")
	private WebElement save;
	
	@FindBy(xpath="//div[@role='listbox']//span[.='Admin']")
	private WebElement URAdmin;
	
	@FindBy(xpath="//div[@role='listbox']//span[.='ESS']")
	private WebElement URESS;
	
	@FindBy(xpath="//div[@role='listbox']//span[.='Enabled']")
	private WebElement StatusEnabled;
	
	@FindBy(xpath="//div[@role='listbox']//span[.='Disabled']")
	private WebElement StatusDisabled;
	
	public void selectUserRole(String userrole) {
		if(userrole.equals("ESS")) {
			URESS.click();
		}
		else {
			URAdmin.click();
		}
	}
	
	public void selectStatus(String status) {
		if(status.equals("Enabled")) {
			StatusEnabled.click();
		}
		else {
			StatusDisabled.click();
		}
	}

	public WebElement getUserRole() {
		return userRole;
	}

	public WebElement getStatus() {
		return status;
	}

	public WebElement getEmpName() {
		return empName;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getConfirmPassword() {
		return confirmPassword;
	}

	public WebElement getSave() {
		return save;
	}

	public WebElement getURAdmin() {
		return URAdmin;
	}

	public WebElement getURESS() {
		return URESS;
	}

	public WebElement getStatusEnabled() {
		return StatusEnabled;
	}

	public WebElement getStatusDisabled() {
		return StatusDisabled;
	}
	
	
	
}
