package com.ft.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class QuotationsPage {

	public QuotationsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add quotation']/parent::button")
	private WebElement addQuotationBtn;
	
	@FindBy(id = "name")
	private WebElement quotationNameEdt;
	
	@FindBy(xpath = "//label[text()='Customer']/../descendant::input")
	private WebElement selectCompanyEdt;
	
	@FindBy(xpath = "//p[text()='New company']/ancestor::button")
	private WebElement createCompanyBtn;
	
	@FindBy(xpath = "//label[text()='Name']/../descendant::input")
	private WebElement companyNameEdt;
	
	@FindBy(xpath = "//span[text()='Save and preview']/parent::button")
	private WebElement saveBtn;
	
	@FindBy(xpath = "//span[text()='Done']/parent::button")
	private WebElement doneBtn;
	
	@FindBy(xpath = "//span[text()='Send quotation']/parent::button/following-sibling::button")
	private WebElement markArrowBtn;
	
	@FindBy(xpath = "//p[text()='Mark as accepted']/ancestor::button")
	private WebElement markAcceptedBtn;
	
	@FindBy(xpath = "//p[text()='Mark as refused']/ancestor::button")
	private WebElement markRefuseddBtn;
	
	@FindBy(xpath = "//span[text()='Mark as refused']/ancestor::button")
	private WebElement confirmRefuseBtn;
	
	@FindBy(xpath = "//span[text()='Convert to invoice']/parent::button/following-sibling::button")
	private WebElement convertArrowBtn;
	
	@FindBy(xpath = "//p[text()='Convert to project']/ancestor::button")
	private WebElement convertToProjectBtn;
	
	@FindBy(xpath = "//p[text()='Project overview']/ancestor::a")
	private WebElement projectOverviewLink;
	
	@FindBy(id = "description_1")
	private WebElement prodDescription;
	
	@FindBy(xpath = "//span[text()='Convert to invoice']/parent::button")
	private WebElement convertToInvoiceBtn;
	
	@FindBy(linkText = "Continue anyway")
	private WebElement continueAnywayBtn;
	
	public WebElement getContinueAnywayBtn() {
		return continueAnywayBtn;
	}

	public WebElement getConvertToInvoiceBtn() {
		return convertToInvoiceBtn;
	}

	public WebElement getProdDescription() {
		return prodDescription;
	}

	public WebElement getAddQuotationBtn() {
		return addQuotationBtn;
	}

	public WebElement getSelectCompanyEdt() {
		return selectCompanyEdt;
	}

	public WebElement getCreateCompanyBtn() {
		return createCompanyBtn;
	}

	public WebElement getCompanyNameEdt() {
		return companyNameEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getDoneBtn() {
		return doneBtn;
	}

	public WebElement getMarkArrowBtn() {
		return markArrowBtn;
	}

	public WebElement getMarkAcceptedBtn() {
		return markAcceptedBtn;
	}

	public WebElement getConvertArrowBtn() {
		return convertArrowBtn;
	}

	public WebElement getConvertToProjectBtn() {
		return convertToProjectBtn;
	}

	public WebElement getProjectOverviewLink() {
		return projectOverviewLink;
	}

	public WebElement getQuotationNameEdt() {
		return quotationNameEdt;
	}

	public WebElement getMarkRefuseddBtn() {
		return markRefuseddBtn;
	}

	public WebElement getConfirmRefuseBtn() {
		return confirmRefuseBtn;
	}
	
	
}
