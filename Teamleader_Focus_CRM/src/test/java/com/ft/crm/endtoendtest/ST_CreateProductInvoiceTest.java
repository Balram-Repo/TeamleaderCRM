package com.ft.crm.endtoendtest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ft.crm.baseutility.BaseClass;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.objectrepositoryutility.CompaniesPage;
import com.ft.crm.objectrepositoryutility.HomePage;
import com.ft.crm.objectrepositoryutility.ProductsPage;
import com.ft.crm.objectrepositoryutility.QuotationsPage;

@Listeners(com.ft.crm.generic.listenters.ListenersImpl.class)
public class ST_CreateProductInvoiceTest extends BaseClass {

	@Test
	public void createProductInvoiceTest() throws Exception {
		UtilityClassObject.getTest().log(Status.INFO, "Retrieving Data From Excel File");
		String prodName = eUtil.getDataFromExcelFile("Products", 1, 0);
		String prodId = eUtil.getDataFromExcelFile("Products", 1, 1)+jUtil.getRandomNumber();
		String prodPrice = eUtil.getDataFromExcelFile("Products", 1, 2);
		String supplierName = eUtil.getDataFromExcelFile("Products", 1, 3)+jUtil.getRandomNumber();

		UtilityClassObject.getTest().log(Status.INFO, "Navigation to Home Page");
		HomePage hp = new HomePage(driver);
		
		UtilityClassObject.getTest().log(Status.INFO, "Creating a Company");
		wUtil.waitForElementToBeClickable(driver, hp.getCompaniesLink()).click();
		CompaniesPage comp = new CompaniesPage(driver);
		wUtil.waitForElementToBeClickable(driver, comp.getAddCompanyBtn()).click();
		wUtil.waitForElementToBeClickable(driver, comp.getCompanyNameEdt()).sendKeys(supplierName);
		comp.getSaveBtn().click();
		
		Thread.sleep(3000);
		UtilityClassObject.getTest().log(Status.INFO, "Navigation to Product Page");
		wUtil.waitForElementToBeClickable(driver, hp.getProductsLink()).click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigation to Product Page");
		ProductsPage pp = new ProductsPage(driver);
		
		UtilityClassObject.getTest().log(Status.INFO, "Adding Product");
		wUtil.waitForVisibilityOfElement(driver, pp.getAddProductBtn()).click();
		wUtil.waitForElementToBeClickable(driver, pp.getProdNameEdt()).sendKeys(prodName);
		pp.getProdIdEdt().sendKeys(prodId);
		pp.getUnitPriceEdt().sendKeys(prodPrice);
		pp.getSupplierCompany().sendKeys(supplierName);
		driver.findElement(By.xpath("//p[text()='"+supplierName+"']")).click();
		wUtil.toSelect(pp.getVatDD(), 3);
		pp.getSaveBtn().click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigation to Companies Page");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", hp.getCompaniesLink());
		wUtil.waitForVisibilityOfElement(driver, comp.getSearchCompany()).sendKeys(supplierName, Keys.ENTER);
		driver.findElement(By.xpath("//span[text()='"+supplierName+"']/parent::a")).click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Adding Product to Company Quotation");
		wUtil.waitForVisibilityOfElement(driver, comp.getAddQuotationBtn()).click();
		QuotationsPage qp = new QuotationsPage(driver);
		Actions act = new Actions(driver);
		act.scrollToElement(qp.getSaveBtn()).perform();
		qp.getSaveBtn().click();
		wUtil.waitForVisibilityOfElement(driver, qp.getDoneBtn()).click();
		
		
		
	}
}
