package com.comcast.hrm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReaLpage {
	WebDriver driver;
	public ReaLpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[contains(@id,'OptinAllowAll')]")
	private WebElement allowAll;
	
	public WebElement getAllowAll() {
		return allowAll;
	}
}
