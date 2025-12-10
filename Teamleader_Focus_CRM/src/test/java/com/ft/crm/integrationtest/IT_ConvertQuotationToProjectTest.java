package com.ft.crm.integrationtest;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ft.crm.baseutility.BaseClass;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.objectrepositoryutility.HomePage;
import com.ft.crm.objectrepositoryutility.QuotationsPage;

@Listeners(com.ft.crm.generic.listenters.ListenersImpl.class)
public class IT_ConvertQuotationToProjectTest extends BaseClass {

	@Test
	public void createQuotationProjectTest() throws Exception {
		UtilityClassObject.getTest().log(Status.INFO, "Reading Data From Excel File");
		String quotationName = eUtil.getDataFromExcelFile("Quotations", 1, 1) + jUtil.getRandomNumber();
		String companyName = eUtil.getDataFromExcelFile("Quotations", 1, 0);

		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Home Page");
		HomePage hp = new HomePage(driver);

		UtilityClassObject.getTest().log(Status.INFO, "Creating Quotations");
		wUtil.waitForElementToBeClickable(driver, hp.getQuotationsLink()).click();

		QuotationsPage qp = new QuotationsPage(driver);
		wUtil.waitForVisibilityOfElement(driver, qp.getAddQuotationBtn()).click();
		wUtil.waitForVisibilityOfElement(driver, qp.getQuotationNameEdt()).sendKeys(quotationName);
		wUtil.waitForVisibilityOfElement(driver, qp.getSelectCompanyEdt()).click();
		qp.getCreateCompanyBtn().click();
		qp.getCompanyNameEdt().sendKeys(companyName);

		Actions act = new Actions(driver);
		act.scrollToElement(qp.getSaveBtn()).perform();
		qp.getSaveBtn().click();
		wUtil.waitForElementToBeClickable(driver, qp.getDoneBtn()).click();

		UtilityClassObject.getTest().log(Status.INFO, "Mark Quotation as Accepted");
		qp.getMarkArrowBtn().click();
		qp.getMarkAcceptedBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Converting Quotation to Project");
		wUtil.waitForElementToBeClickable(driver, qp.getConvertArrowBtn()).click();
		qp.getConvertToProjectBtn().click();
		wUtil.waitForElementToBeClickable(driver, qp.getProjectOverviewLink()).click();

		String quotationInfo = wUtil
				.waitForVisibilityOfElement(driver, driver.findElement(By.xpath("//p[text()='" + quotationName + "']")))
				.getText();
		Assert.assertEquals(quotationInfo, quotationName);
		UtilityClassObject.getTest().log(Status.PASS, "Quotaion is converted to Project and is shown in Project");

	}
}
