package com.ft.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CompaniesPage {

	public CompaniesPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add company']/parent::button")
	private WebElement addCompanyBtn;
	
	@FindBy(name = "name")
	private WebElement companyNameEdt;
	
	@FindBy(xpath = "//button[@data-appcues-id='company-information-save']")
	private WebElement saveBtn;
	
	@FindBy(xpath = "//h5[@class='companies_d8TR0 companies_ElpBD companies_ecAzR companies_eqyeX break-word']")
	private WebElement companyNameInfo;
	
	@FindBy(id = "linked-contacts-widget")
	private WebElement linkedContactsDD;
	
	@FindBy(xpath = "//p[text()='Link contact']/ancestor::button")
	private WebElement linkContactBtn;
	
	@FindBy(id = "react-select-company_add_related_contact_select_contact-input")
	private WebElement selectContactEdt;
	
	@FindBy(xpath = "//span[text()='Save']/parent::button")
	private WebElement contactSaveBtn;
	
	@FindBy(id = "active-projects-widget")
	private WebElement projectsWidget;
	
	@FindBy(xpath = "//p[text()='Add project']/ancestor::button")
	private WebElement addProjectIcon;
	
	@FindBy(xpath = "//span[text()='Add project']/parent::button")
	private WebElement addProjectBtn;
	
	@FindBy(name = "search")
	private WebElement searchCompany;
	
	@FindBy(xpath = "//h3[text()='Quotations']/../../button")
	private WebElement addQuotationBtn;
	
	public WebElement getAddQuotationBtn() {
		return addQuotationBtn;
	}

	public WebElement getSearchCompany() {
		return searchCompany;
	}

	public WebElement getSelectContactEdt() {
		return selectContactEdt;
	}

	public WebElement getAddCompanyBtn() {
		return addCompanyBtn;
	}

	public WebElement getCompanyNameEdt() {
		return companyNameEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getCompanyNameInfo() {
		return companyNameInfo;
	}

	public WebElement getLinkedContactsDD() {
		return linkedContactsDD;
	}

	public WebElement getLinkContactBtn() {
		return linkContactBtn;
	}

	public WebElement getContactSaveBtn() {
		return contactSaveBtn;
	}

	public WebElement getProjectsWidget() {
		return projectsWidget;
	}

	public WebElement getAddProjectBtn() {
		return addProjectBtn;
	}

	public WebElement getAddProjectIcon() {
		return addProjectIcon;
	}
	

}