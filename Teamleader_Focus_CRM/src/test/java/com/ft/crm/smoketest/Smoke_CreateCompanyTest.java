package com.ft.crm.smoketest;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ft.crm.baseutility.BaseClass;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.objectrepositoryutility.CompaniesPage;
import com.ft.crm.objectrepositoryutility.HomePage;

@Listeners(com.ft.crm.generic.listenters.ListenersImpl.class)
public class Smoke_CreateCompanyTest extends BaseClass{

	@Test
	public void createCompanyTest() throws Exception {
		UtilityClassObject.getTest().log(Status.INFO, "Reading Data From Excel File");
		String companyName = eUtil.getDataFromExcelFile("Companies", 1, 0);
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Home Page");
		HomePage hp = new HomePage(driver);
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Companies Page");
		wUtil.waitForElementToBeClickable(driver, hp.getCompaniesLink()).click();

		
		UtilityClassObject.getTest().log(Status.INFO, "Creating new company");
		CompaniesPage comp = new CompaniesPage(driver);
		wUtil.waitForElementToBeClickable(driver, comp.getAddCompanyBtn()).click();
		wUtil.waitForElementToBeClickable(driver, comp.getCompanyNameEdt()).sendKeys(companyName);
		comp.getSaveBtn().click();
		
		wUtil.waitForVisibilityOfElement(driver, comp.getCompanyNameInfo());
		String actualName = comp.getCompanyNameInfo().getText();
		boolean status = actualName.contains(companyName);
		Assert.assertEquals(status, true);
		UtilityClassObject.getTest().log(Status.PASS, "Company Name Verified");

	}
}
