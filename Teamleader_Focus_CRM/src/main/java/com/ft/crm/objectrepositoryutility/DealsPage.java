package com.ft.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DealsPage {

	public DealsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add deal']/parent::button")
	private WebElement addDealBtn;
	
	@FindBy(id = "title")
	private WebElement dealTitleEdt;
	
	@FindBy(xpath = "//label[text()='Customer']/../descendant::input")
	private WebElement selectCompanyEdt;
	
	@FindBy(xpath = "//p[text()='New company']/ancestor::button")
	private WebElement createCompanyBtn;
	
	@FindBy(id = "name")
	private WebElement companyNameEdt;
	
	@FindBy(xpath = "//h3[text()='Follow up on your open deal']/../descendant::button")
	private WebElement followDealPlusIcon;
	
	@FindBy(xpath = "//p[text()='Quotation']/ancestor::button")
	private WebElement createQuotationBtn;
	
	public WebElement getCompanyNameEdt() {
		return companyNameEdt;
	}

	@FindBy(id = "thebutton")
	private WebElement saveBtn;

	public WebElement getAddDealBtn() {
		return addDealBtn;
	}

	public WebElement getFollowDealPlusIcon() {
		return followDealPlusIcon;
	}

	public WebElement getCreateQuotationBtn() {
		return createQuotationBtn;
	}

	public WebElement getDealTitleEdt() {
		return dealTitleEdt;
	}

	public WebElement getSelectCompanyEdt() {
		return selectCompanyEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getCreateCompanyBtn() {
		return createCompanyBtn;
	}
	
	
}
