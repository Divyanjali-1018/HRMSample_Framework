package com.comcast.hrm.pom;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMPage {
	WebDriver driver;
	public PIMPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//nav[@class='oxd-topbar-body-nav']//li[.='Add Employee']")
	private WebElement addEmployeeBtn;
	
	@FindBy(xpath="//div[@class='--name-grouped-field']//input[@name='firstName']")
	private WebElement empFirstname;
	
	@FindBy(xpath="//div[@class='--name-grouped-field']//input[@name='middleName']")
	private WebElement empMiddlename;
	
	@FindBy(xpath="//div[@class='--name-grouped-field']//input[@name='lastName']")
	private WebElement empLastname;
	
	@FindBy(xpath="//div[@class='oxd-grid-item oxd-grid-item--gutters' and contains(.,'Employee Id')]//input")
	private WebElement empID;
	
	@FindBy(xpath="//button[@type='submit' and .=' Save ']")
	private WebElement saveBtn;
	
	@FindBy(xpath="//input[@type='file']")
	private WebElement upload;
	
	@FindBy(xpath="//h6[contains(.,'Personal Details')]")
	private WebElement personal;
	
	public WebElement getPersonal() {
		return personal;
	}


	public WebElement getUpload() {
		return upload;
	}


	public void errors(WebDriver driver) {
		List<WebElement> errors = driver.findElements(By.xpath("//span[contains(@class,'oxd-input-field-error-message')]"));
		for(WebElement error:errors) {
			String msg=error.getText();
			System.out.println(msg+" fields are empty");
			System.out.println(error.getCssValue("color"));	
		}
	}
	
	
//	@FindBy(className="oxd-form-loader")
//	private WebElement formloader;
	
//	
//	public WebElement getFormloader() {
//		return formloader;
//	}
	
	public WebElement getEmpID() {
		return empID;
	}

	public WebElement getAddEmployeeBtn() {
		return addEmployeeBtn;
	}

	public WebElement getEmpFirstname() {
		return empFirstname;
	}

	public WebElement getEmpMiddlename() {
		return empMiddlename;
	}

	public WebElement getEmpLastname() {
		return empLastname;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
}
