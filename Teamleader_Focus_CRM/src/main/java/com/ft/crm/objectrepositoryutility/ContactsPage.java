package com.ft.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {

	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add contact']/parent::button")
	private WebElement addContactBtn;
	
	@FindBy(name = "lastName")
	private WebElement lastnameEdt;
	
	@FindBy(xpath = "//span[text()='Save']/parent::button")
	private WebElement saveBtn;

	public WebElement getAddContactBtn() {
		return addContactBtn;
	}

	public WebElement getLastnameEdt() {
		return lastnameEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	
}
