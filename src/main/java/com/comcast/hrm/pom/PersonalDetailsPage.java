package com.comcast.hrm.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PersonalDetailsPage {
	WebDriver driver;
	public PersonalDetailsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//h6[.='Personal Details']")
	private WebElement detailsText;
	


	@FindBy(xpath="//div[contains(@class,'oxd-grid-item oxd-grid-item--gutters') and contains(.,'Other Id')]//input")
	private WebElement otherId;
	
	@FindBy(xpath="//div[contains(@class,'oxd-grid-item oxd-grid-item--gutters') and contains(.,'Nationality')]//div[@class='oxd-select-text-input']")
	private WebElement nationality;
	
	@FindBy(xpath="//div[contains(@class,'oxd-grid-item oxd-grid-item--gutters') and contains(.,'Marital Status')]//div[@class='oxd-select-text-input']")
	private WebElement maritalStatus;
	
	@FindBy(xpath="//div[contains(@class,'oxd-grid-item oxd-grid-item--gutters') and contains(.,'Date of Birth')]//input[@class='oxd-input oxd-input--active']")
	private WebElement DOB;
	
	@FindBy(xpath="//div[contains(@class,'month-selected')]//i[contains(@class,'button__icon')]")
	private WebElement month;
	
	@FindBy(xpath="//div[contains(@class,'selector-year')]//i[contains(@class,'button__icon')]")
	private WebElement year;
	
	@FindBy(xpath="//div[contains(@class,'orangehrm-vertical-padding') and contains(.,'Personal Details')]//button[@type='submit']")
	private WebElement saveBtn;
	
	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement selectGender(String gender) {
		return driver.findElement(By.xpath("//div[@class='oxd-radio-wrapper']//label[.='"+gender+"']"));
	}
	
	public WebElement getMonth() {
		return month;
	}

	public WebElement getYear() {
		return year;
	}

	public WebElement selectMonth(String month) {
		return driver.findElement(By.xpath("//ul[@class='oxd-calendar-dropdown']//li[.='"+month+"']"));
	}
	
	public WebElement selectYear(String year) {
		return driver.findElement(By.xpath("//ul[@class='oxd-calendar-dropdown']//li[.='"+year+"']"));
	}
	
	public WebElement selectDate(String date) {
		return driver.findElement(By.xpath("//div[contains(@class,'dates-grid')]//descendant::div[@class='oxd-calendar-date-wrapper' and .='18']"));
	}
	
	public WebElement selectNationality(String nationality) {
		return driver.findElement(By.xpath("//div[@role='listbox']//div//span[.='"+nationality+"']"));
	}
	
	public WebElement selectMaritalStatus(String status) {
		return driver.findElement(By.xpath("//div[@role='listbox']//div//span[.='"+status+"']"));
	}
	
	public WebElement getOtherId() {
		return otherId;
	}

	public WebElement getNationality() {
		return nationality;
	}

	public WebElement getMaritalStatus() {
		return maritalStatus;
	}

	public WebElement getDOB() {
		return DOB;
	}
	public WebElement getDetailsText() {
		return detailsText;
	}
}
