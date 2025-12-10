package com.ft.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//button[@title='My profile']")
	private WebElement myProfileBtn;
	
	@FindBy(xpath = "//p[text()='Logout']/ancestor::button")
	private WebElement logoutBtn;
	
	@FindBy(xpath = "//a[@data-appcues-id='primary-navigation-calendar']")
	private WebElement calenderLink;
	
	@FindBy(xpath = "//a[@data-appcues-id='primary-navigation-companies']")
	private WebElement companiesLink;
	
	@FindBy(xpath = "//a[@data-appcues-id='primary-navigation-contacts']")
	private WebElement contactsLink;
	
	@FindBy(xpath = "//a[@data-appcues-id='primary-navigation-deals2']")
	private WebElement dealsLink;
	
	@FindBy(xpath = "//a[@data-appcues-id='primary-navigation-quotations']")
	private WebElement quotationsLink;
	
	@FindBy(xpath = "//a[@data-appcues-id='primary-navigation-projects2']")
	private WebElement projectsLink;
	
	
	@FindBy(xpath = "//a[@data-appcues-id='primary-navigation-expenses']")
	private WebElement expensesLink;
	
	@FindBy(xpath = "//a[@data-appcues-id='primary-navigation-invoices']")
	private WebElement revenueLink;
	
	@FindBy(xpath = "//a[@data-appcues-id='primary-navigation-products']")
	private WebElement productsLink;
	
	public WebElement getMyProfileBtn() {
		return myProfileBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public WebElement getCalenderLink() {
		return calenderLink;
	}

	public WebElement getCompaniesLink() {
		return companiesLink;
	}

	public WebElement getContactsLink() {
		return contactsLink;
	}

	public WebElement getDealsLink() {
		return dealsLink;
	}

	public WebElement getQuotationsLink() {
		return quotationsLink;
	}

	public WebElement getProjectsLink() {
		return projectsLink;
	}

	public WebElement getExpensesLink() {
		return expensesLink;
	}

	public WebElement getRevenueLink() {
		return revenueLink;
	}

	public WebElement getProductsLink() {
		return productsLink;
	}

	public void logout(WebDriver driver) {
		myProfileBtn.click();
		logoutBtn.click();
	}
}
