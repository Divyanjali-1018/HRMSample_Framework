package com.comcast.generic.BaseClass;

import java.io.IOException;
import java.sql.SQLException;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.comcast.hrm.ThreadLocalUtility.UtilityClassObject;
import com.comcast.hrm.databaseUtility.DatabaseUtility;
import com.comcast.hrm.fileUtility.PropertiesUtility;
import com.comcast.hrm.pom.HomePage;
import com.comcast.hrm.pom.LoginPage;
import com.comcast.hrm.webDriverUtility.WebDriverUtility;

@Listeners(com.comcast.generic.LisImp.ExtentListener.class)
public class BaseClass {
//	public static WebDriver sdriver;
	public WebDriver driver;
	DatabaseUtility db=new DatabaseUtility();
	PropertiesUtility prop=new PropertiesUtility();
	WebDriverUtility wu=new WebDriverUtility();

	@BeforeSuite(alwaysRun=true)
	public void BS() throws IOException, SQLException {
		db.connectToDB();
		System.out.println("DB connection");
	}

	@BeforeClass(alwaysRun=true)
	@Parameters({"browser"})
	public void launchBrowser(@Optional ("chrome") String BROWSER) throws IOException {
//		String BROWSER=prop.getDataFromPropFile("browser");
		String URL=System.getProperty("browser",prop.getDataFromPropFile("url")) ;
		
		HashMap<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("download.defaultDirectory()", "C:\\crm data");
		prefs.put("download.prompt_for_download", false);
		ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		
		driver=wu.LaunchBrowser(BROWSER,options);
		UtilityClassObject.setDriver(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		System.out.println("Launch Browser");
	}

	@BeforeMethod(alwaysRun=true)
	public void Login() throws IOException {
		String un=System.getProperty("username",prop.getDataFromPropFile("admin.username")) ;
		//String un = prop.getDataFromPropFile("admin.username");
		String pswd=System.getProperty("password",prop.getDataFromPropFile("admin.password")) ;
		//String pswd = prop.getDataFromPropFile("admin.password");

		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(un);
		lp.getPassword().sendKeys(pswd);
		lp.getLogin().click();	
	}

	@AfterMethod(alwaysRun=true)
	public void Logout() {
		HomePage hp=new HomePage(driver);
		hp.logout();
		System.out.println("Logout");
	}

	@AfterClass(alwaysRun=true)
	public void closeBrowser() {
		if(driver!=null) {
			driver.quit();
		}
		System.out.println("Close Browser");
	}

	@AfterSuite(alwaysRun=true)
	public void AS() throws SQLException {
		db.closeConnection();
		System.out.println("Close DB connection");
	}
}