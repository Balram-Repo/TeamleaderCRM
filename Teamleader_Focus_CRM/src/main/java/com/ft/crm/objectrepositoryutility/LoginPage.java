package com.ft.crm.objectrepositoryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "email")
	private WebElement emailEdt;
	
	@FindBy(name = "password")
	private WebElement passwordEdt;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginBtn;

	public WebElement getEmailEdt() {
		return emailEdt;
	}
	@FindBy(id = "CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll")
	private WebElement cookies;

	public WebElement getCookies() {
		return cookies;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
	
	
	
	public void loginToApp(String url, String email, String password) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(url);
		driver.manage().window().maximize();
		try {
			cookies.click();
		} catch (Exception e) {
		}
		emailEdt.sendKeys(email);
		passwordEdt.sendKeys(password);
		loginBtn.click();
	}
}
