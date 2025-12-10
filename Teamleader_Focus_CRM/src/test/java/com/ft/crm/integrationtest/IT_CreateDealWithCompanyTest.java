package com.ft.crm.integrationtest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ft.crm.baseutility.BaseClass;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.objectrepositoryutility.CompaniesPage;
import com.ft.crm.objectrepositoryutility.DealsPage;
import com.ft.crm.objectrepositoryutility.HomePage;

@Listeners(com.ft.crm.generic.listenters.ListenersImpl.class)
public class IT_CreateDealWithCompanyTest extends BaseClass{

	@Test
	public void createDealWithCompanyTest() throws Exception {
		UtilityClassObject.getTest().log(Status.INFO, "Reading Data From Excel File");
		String dealTitle = eUtil.getDataFromExcelFile("Deals", 1, 0);
		String companyName = eUtil.getDataFromExcelFile("Companies", 1, 0);

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Home Page");
		HomePage hp = new HomePage(driver);

		UtilityClassObject.getTest().log(Status.INFO, "Creating Company");
		wUtil.waitForElementToBeClickable(driver, hp.getCompaniesLink()).click();
		CompaniesPage comp = new CompaniesPage(driver);
		wUtil.waitForElementToBeClickable(driver, comp.getAddCompanyBtn()).click();
		wUtil.waitForElementToBeClickable(driver, comp.getCompanyNameEdt()).sendKeys(companyName);
		comp.getSaveBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Creating Deal with Company");
		wUtil.waitForElementToBeClickable(driver, hp.getDealsLink()).click();
		Thread.sleep(6000);
		DealsPage dp = new DealsPage(driver);
		dp.getAddDealBtn().click();
		wUtil.waitForVisibilityOfElement(driver, dp.getDealTitleEdt()).sendKeys(dealTitle);
		dp.getSelectCompanyEdt().click();
		dp.getCreateCompanyBtn().click();
		dp.getCompanyNameEdt().sendKeys(companyName);
		dp.getSaveBtn().click();

		String actName = driver.findElement(By.linkText(companyName)).getText();
		boolean companyStatus = actName.contains(companyName);
		Assert.assertEquals(companyStatus, true);
		UtilityClassObject.getTest().log(Status.PASS, "Company is shown in Deal");

		driver.findElement(By.linkText(companyName)).click();
		String actTitle = driver.findElement(By.xpath("//p[text()='" + dealTitle + "']/parent::a")).getText();
		boolean titleStatus = actTitle.contains(dealTitle);
		Assert.assertEquals(titleStatus, true);
		UtilityClassObject.getTest().log(Status.PASS, "Deal is shown in Company");

	}
}
