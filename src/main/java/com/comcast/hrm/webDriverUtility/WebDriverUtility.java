package com.comcast.hrm.webDriverUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	WebDriver driver;
	public WebDriver LaunchBrowser(String browser) {
		if(browser.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(browser.equals("edge")) {
			driver=new EdgeDriver();
		}
		else if(browser.equals("safari")) {
			driver=new SafariDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		return driver;
		
	}
	
	public WebDriver LaunchBrowser(String browser,ChromeOptions options) {
		if(browser.equals("chrome")) {
			driver=new ChromeDriver(options);
		}
		else if(browser.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(browser.equals("edge")) {
			driver=new EdgeDriver();
		}
		else if(browser.equals("safari")) {
			driver=new SafariDriver();
		}
		else {
			driver=new ChromeDriver();
		}
		return driver;
		
	}
	
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void waitImplicitly(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	public void waitForVisibilityOfElement(WebDriver driver, WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(25));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void waitForElementToBeLocated(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void waitForPresenceOfElement(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.presenceOfElementLocated((By) element));
	}
	public void waitForInvisibilityOfElement(WebDriver driver, WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.invisibilityOf(element));
	}
	public void waitForLoaderToDisappear(WebDriver driver, By loader) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
	}
	public void waitForElementToBeClickable(WebDriver driver, WebElement element) {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public String takeScreenshot(WebDriver driver,String outputtype) throws IOException {
		String ss;
		TakesScreenshot ts=(TakesScreenshot)driver;
		JavaUtility ju=new JavaUtility();
		int num=ju.getRandomNumber();
		if(outputtype.equals("file"))
		{
		File source=ts.getScreenshotAs(OutputType.FILE);
		File target=new File("./Screenshot/admin_search"+num+".png");
		target.getParentFile().mkdirs();
		FileHandler.copy(source, target);
		ss=null;
		}
		else {
			ss=ts.getScreenshotAs(OutputType.BASE64);
		}
		return ss;
	}
	public void scrollDownUsingJSE(WebDriver driver) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0,500);");
	}
	public void scrollUpUsingJSE(WebDriver driver) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,-500);");
	}
	public void scrollIntoView(WebDriver driver,WebElement ele) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
	}
	public void clickUsingJSE(WebDriver driver,WebElement ele) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", ele);
	}
	public void waitWithPoll(WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.pollingEvery(Duration.ofSeconds(20));
	}
}
