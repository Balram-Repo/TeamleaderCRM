package com.ft.crm.integrationtest;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ft.crm.baseutility.BaseClass;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.objectrepositoryutility.CompaniesPage;
import com.ft.crm.objectrepositoryutility.ContactsPage;
import com.ft.crm.objectrepositoryutility.HomePage;

@Listeners(com.ft.crm.generic.listenters.ListenersImpl.class)
public class IT_CreateCompanyWithContactTest extends BaseClass{

	@Test
	public void createCompanyLinkWithContactTest() throws Exception {
		UtilityClassObject.getTest().log(Status.INFO, "Reading Data From Excel File");
		String companyName = eUtil.getDataFromExcelFile("Companies", 1, 0);
		String lastname = eUtil.getDataFromExcelFile("Contacts", 1, 0);

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Home Page");
		HomePage hp = new HomePage(driver);

		UtilityClassObject.getTest().log(Status.INFO, "Creating Contact");
		wUtil.waitForElementToBeClickable(driver, hp.getContactsLink()).click();
		ContactsPage ctp = new ContactsPage(driver);
		wUtil.waitForElementToBeClickable(driver, ctp.getAddContactBtn()).click();
		wUtil.waitForVisibilityOfElement(driver, ctp.getLastnameEdt()).sendKeys(lastname);
		ctp.getSaveBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating Company");
		hp.getCompaniesLink().click();
		CompaniesPage comp = new CompaniesPage(driver);
		wUtil.waitForElementToBeClickable(driver, comp.getAddCompanyBtn()).click();
		wUtil.waitForElementToBeClickable(driver, comp.getCompanyNameEdt()).sendKeys(companyName);
		comp.getSaveBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Linking Company with Contact");
		wUtil.waitForElementToBeClickable(driver, comp.getLinkedContactsDD()).click();
		comp.getLinkContactBtn().click();
		wUtil.waitForElementToBeClickable(driver, comp.getSelectContactEdt()).sendKeys(lastname, Keys.ENTER);
		comp.getContactSaveBtn().click();

		String linkedContactName = driver.findElement(By.xpath("//h5[text()='" + lastname + "']")).getText();
		boolean status = linkedContactName.contains(lastname);
		Assert.assertEquals(status, true);
		UtilityClassObject.getTest().log(Status.PASS, "Contact linked with Company Successfully");

	}
}
