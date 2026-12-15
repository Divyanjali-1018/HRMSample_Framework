package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {
	WebDriver driver;
	public AdminPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[contains(@class,'oxd-grid-item--gutters') and contains(.,'Username')]/descendant::input")
	private WebElement username;
	
	@FindBy(xpath="//button[contains(.,' Search ')]")
	private WebElement search;
	
	@FindBy(xpath="//button[contains(.,' Add ')]")
	private WebElement add;
	
	@FindBy(xpath="//span[contains(@class,'oxd-topbar-body-nav-tab-item') and contains(.,'Job ')]")
	private WebElement job;
	
	@FindBy(xpath="//span[contains(@class,'oxd-topbar-body-nav-tab-item') and contains(.,'Job ')]/following-sibling::ul//a[contains(.,'Job Titles')]")
	private WebElement jobTitles;
	
	@FindBy(xpath="//div[contains(@class,'orangehrm-vertical-padding')]")
	private WebElement record;
	
	@FindBy(xpath="//div[@class='oxd-layout-footer']")
	private WebElement footer;
	
	@FindBy(xpath="//a[.='OrangeHRM, Inc']")
	private WebElement footerLink;
	
	public WebElement getFooterLink() {
		return footerLink;
	}

	public WebElement getFooter() {
		return footer;
	}

	public WebElement getRecord() {
		return record;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getSearch() {
		return search;
	}

	public WebElement getAdd() {
		return add;
	}

	public WebElement getJob() {
		return job;
	}

	public WebElement getJobTitles() {
		return jobTitles;
	}
	
}
