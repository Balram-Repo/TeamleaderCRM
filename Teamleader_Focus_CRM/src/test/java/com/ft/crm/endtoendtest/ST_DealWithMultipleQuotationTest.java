package com.ft.crm.endtoendtest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ft.crm.baseutility.BaseClass;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.objectrepositoryutility.DealsPage;
import com.ft.crm.objectrepositoryutility.HomePage;
import com.ft.crm.objectrepositoryutility.QuotationsPage;

@Listeners(com.ft.crm.generic.listenters.ListenersImpl.class)
public class ST_DealWithMultipleQuotationTest extends BaseClass{

	@Test
	public void dealWithMultipleQuotationsTest() throws Exception {
		UtilityClassObject.getTest().log(Status.INFO, "Retrieving Data From Excel File");
		String dealTitle = eUtil.getDataFromExcelFile("Deals", 1, 0);
		String companyName = eUtil.getDataFromExcelFile("Companies", 1, 0);
		String quotationNameBasic = eUtil.getDataFromExcelFile("Quotations", 2, 1) + jUtil.getRandomNumber();
		String quotationNamePremium = eUtil.getDataFromExcelFile("Quotations", 3, 1) + jUtil.getRandomNumber();

		Actions act = new Actions(driver);
		UtilityClassObject.getTest().log(Status.INFO, "Navigation to Home Page");
		HomePage hp = new HomePage(driver);

		UtilityClassObject.getTest().log(Status.INFO, "Create Deal with Company");
		wUtil.waitForElementToBeClickable(driver, hp.getDealsLink()).click();
		Thread.sleep(6000);
		DealsPage dp = new DealsPage(driver);
		dp.getAddDealBtn().click();
		wUtil.waitForVisibilityOfElement(driver, dp.getDealTitleEdt()).sendKeys(dealTitle);
		dp.getSelectCompanyEdt().click();
		dp.getCreateCompanyBtn().click();
		dp.getCompanyNameEdt().sendKeys(companyName);
		dp.getSaveBtn().click();

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", dp.getFollowDealPlusIcon());
		js.executeScript("arguments[0].click()", dp.getCreateQuotationBtn());

		UtilityClassObject.getTest().log(Status.INFO, "Creating Basic Quotation");
		QuotationsPage qp = new QuotationsPage(driver);
		qp.getQuotationNameEdt().sendKeys(quotationNameBasic);
		act.scrollToElement(qp.getSaveBtn()).perform();
		qp.getSaveBtn().click();
		js.executeScript("arguments[0].click()", qp.getDoneBtn());
		Thread.sleep(3000);

		js.executeScript("arguments[0].click()", dp.getFollowDealPlusIcon());
		js.executeScript("arguments[0].click()", dp.getCreateQuotationBtn());

		UtilityClassObject.getTest().log(Status.INFO, "Creating Premium Quotation");
		qp.getQuotationNameEdt().sendKeys(quotationNamePremium);
		act.scrollToElement(qp.getSaveBtn()).perform();
		qp.getSaveBtn().click();
		js.executeScript("arguments[0].click()", qp.getDoneBtn());

		js.executeScript("arguments[0].click()", driver.findElement(By
				.xpath("//p[text()='" + quotationNameBasic + "']/ancestor::tr/descendant::button[@title='Actions']")));
		js.executeScript("arguments[0].click()", qp.getMarkRefuseddBtn());
		wUtil.waitForElementToBeClickable(driver, qp.getConfirmRefuseBtn()).click();

		js.executeScript("arguments[0].click()", driver.findElement(By.xpath(
				"//p[text()='" + quotationNamePremium + "']/ancestor::tr/descendant::button[@title='Actions']")));
		js.executeScript("arguments[0].click()", qp.getMarkAcceptedBtn());

		Thread.sleep(3000);
		String basicQuotStatus = driver
				.findElement(By.xpath(
						"//p[text()='" + quotationNameBasic + "']/ancestor::tr/descendant::span[@class='Ntwwi']"))
				.getText();
		String premiumQuotStatus = driver
				.findElement(By.xpath(
						"//p[text()='" + quotationNamePremium + "']/ancestor::tr/descendant::span[@class='Ntwwi']"))
				.getText();

		Assert.assertEquals(basicQuotStatus, "Refused");
		UtilityClassObject.getTest().log(Status.PASS, "Quotation Status Confirmed");
		Assert.assertEquals(premiumQuotStatus, "Accepted");
		UtilityClassObject.getTest().log(Status.PASS, "Quotation Status Confirmed");

	}
}
