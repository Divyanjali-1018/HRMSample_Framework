package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MaintainencePage {
	WebDriver driver;
	public MaintainencePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[.='Access Records']")
	private WebElement accessRecordBtn;
	
	@FindBy(xpath="//input[contains(@placeholder,'hints...')]")
	private WebElement empName;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement search;
	
	@FindBy(xpath="//h6[.='Selected Employee']")
	private WebElement selectedEmp;
	
	@FindBy(xpath="//button[.=' Download ']")
	private WebElement download;
	
	
	public WebElement getDownload() {
		return download;
	}


	public WebElement getSelectedEmp() {
		return selectedEmp;
	}


	public WebElement getSearch() {
		return search;
	}


	public WebElement getAccessRecordBtn() {
		return accessRecordBtn;
	}
	

	public WebElement getEmpName() {
		return empName;
	}
}
