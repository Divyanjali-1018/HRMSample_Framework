package com.comcast.hrm.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class JobTitlePage {
    WebDriver driver;

    public JobTitlePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//button[contains(.,' Add ')]")
    private WebElement addBtn;

    @FindBy(xpath="//div[contains(@class,'oxd-form-row') and contains(.,'Job Title')]//input")
    private WebElement jobTitletextFeild;

    @FindBy(xpath="//div[contains(@class,'oxd-form-row') and contains(.,'Job Description')]//textarea")
    private WebElement jobDescriptionField;

    @FindBy(xpath="//button[@type='submit' and contains(.,'Save')]")
    private WebElement saveBtn;

    @FindBy(xpath="//button[.=' Yes, Delete ']")
    private WebElement confirmDelete;


    public WebElement getDeleteIcon(String jobTitle) {
        return driver.findElement(By.xpath(
            "//div[contains(@class,'oxd-padding-cell') and .='" + jobTitle + "']"
            + "/ancestor::div[contains(@class,'row--with-border')]"
            + "//i[contains(@class,'bi-trash')]"));
    }

    public WebElement getAddBtn() { return addBtn; }
    public WebElement getJobTitletextFeild() { return jobTitletextFeild; }
    public WebElement getJobDescriptionField() { return jobDescriptionField; }
    public WebElement getSaveBtn() { return saveBtn; }
    public WebElement getConfirmDelete() { return confirmDelete; }
}