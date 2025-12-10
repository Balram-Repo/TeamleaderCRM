package com.ft.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {

	public ProductsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add product']/parent::button")
	private WebElement addProductBtn;
	
	@FindBy(id = "name")
	private WebElement prodNameEdt;
	
	@FindBy(id = "external_id")
	private WebElement prodIdEdt;

	public WebElement getAddProductBtn() {
		return addProductBtn;
	}

	@FindBy(id = "thebutton")
	private WebElement saveBtn;
	
	@FindBy(xpath = "//span[@class='e c0']")
	private WebElement prodNameInfo;
	
	@FindBy(xpath = "//span[@class='e c1']")
	private WebElement prodIdInfo;
	
	@FindBy(id = "vat")
	private WebElement vatDD;
	
	@FindBy(xpath = "//div[text()='Select supplier...']/following-sibling::div/child::input")
	private WebElement supplierCompany;
	
	@FindBy(xpath = "//label[text()='Unit price']/following-sibling::input")
	private WebElement unitPriceEdt;

	public WebElement getProdNameEdt() {
		return prodNameEdt;
	}

	public WebElement getProdIdEdt() {
		return prodIdEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getProdNameInfo() {
		return prodNameInfo;
	}

	public WebElement getProdIdInfo() {
		return prodIdInfo;
	}

	public WebElement getVatDD() {
		return vatDD;
	}

	public WebElement getSupplierCompany() {
		return supplierCompany;
	}

	public WebElement getUnitPriceEdt() {
		return unitPriceEdt;
	}
	
}
