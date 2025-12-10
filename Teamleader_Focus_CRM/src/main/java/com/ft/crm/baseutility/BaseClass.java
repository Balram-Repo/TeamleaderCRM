package com.ft.crm.baseutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.ft.crm.generic.databaseutility.DatabaseUtility;
import com.ft.crm.generic.fileutility.ExcelFileUtility;
import com.ft.crm.generic.fileutility.PropertiesFileUtility;
import com.ft.crm.generic.webdriverutility.JavaUtility;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.generic.webdriverutility.WebDriverUtility;
import com.ft.crm.objectrepositoryutility.HomePage;
import com.ft.crm.objectrepositoryutility.LoginPage;

public class BaseClass {

	public DatabaseUtility dbUtil = new DatabaseUtility();
	public PropertiesFileUtility pUtil = new PropertiesFileUtility();
	public ExcelFileUtility eUtil = new ExcelFileUtility();
	public WebDriverUtility wUtil = new WebDriverUtility();
	public JavaUtility jUtil = new JavaUtility();
	public WebDriver driver;
	public static WebDriver sDriver;

	@BeforeSuite(alwaysRun = true)
	public void beforeSuiteConfig() {
		Reporter.log("=== DB Connection Set, Report Config ===", true);
		dbUtil.getDbConnection();
	}

	@AfterSuite(alwaysRun = true)
	public void afterSuiteConfig() {
		Reporter.log("=== DB Connection Close, Report Backup ===", true);
	}

	@BeforeClass(alwaysRun = true)
	public void beforeClassConfig() throws Exception {
		Reporter.log("=== Launch Browser ===", true);
		String BROWSER = pUtil.getDataFromPropertyFile("browser");

		switch (BROWSER) {
		case "chrome":
			driver = new ChromeDriver();
			break;

		case "firefox":
			driver = new FirefoxDriver();
			break;

		case "edge":
			driver = new EdgeDriver();
			break;

		default:
			driver = new ChromeDriver();
			break;
		}
		sDriver = driver;
		UtilityClassObject.setDriver(driver);
	}

	@AfterClass(alwaysRun = true)
	public void afterClassConfig() {
		Reporter.log("=== Close the Browser ===", true);
		driver.quit();
	}

	@BeforeMethod(alwaysRun = true)
	public void beforeMethodConfig() throws Exception {
		Reporter.log("=== Login to Applocation ===");
		String URL = System.getProperty("url", pUtil.getDataFromPropertyFile("url"));
		String EMAIL = System.getProperty("email", pUtil.getDataFromPropertyFile("email"));
		String PASSWORD = System.getProperty("password", pUtil.getDataFromPropertyFile("password"));
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, EMAIL, PASSWORD);

	}

	@AfterMethod(alwaysRun = true)
	public void afterMethodCongig() {
		Reporter.log("=== Logout of Application ===", true);
		HomePage hp = new HomePage(driver);
		hp.logout(driver);
	}

}
