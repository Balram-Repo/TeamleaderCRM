package com.ft.crm.smoketest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ft.crm.baseutility.BaseClass;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.objectrepositoryutility.HomePage;
import com.ft.crm.objectrepositoryutility.ProductsPage;
@Listeners(com.ft.crm.generic.listenters.ListenersImpl.class)
public class Smoke_CreateProductTest extends BaseClass{

	@Test
	public void createProductTest() throws Exception {
		UtilityClassObject.getTest().log(Status.INFO, "Reading Data From Excel File");
		String productName = eUtil.getDataFromExcelFile("Products", 1, 0);
		String productId = eUtil.getDataFromExcelFile("Products", 1, 1)+jUtil.getRandomNumber();
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Home Page");
		HomePage hp = new HomePage(driver);
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Products Page");
		wUtil.waitForElementToBeClickable(driver, hp.getProductsLink()).click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Creating new Product");
		ProductsPage pp = new ProductsPage(driver);
		wUtil.waitForVisibilityOfElement(driver, pp.getAddProductBtn()).click();
		wUtil.waitForVisibilityOfElement(driver, pp.getProdNameEdt()).sendKeys(productName);
		pp.getProdIdEdt().sendKeys(productId);
		pp.getSaveBtn().click();
		
		String actName = wUtil.waitForVisibilityOfElement(driver, pp.getProdNameInfo()).getText();
		String actId = driver.findElement(By.xpath("//span[text()='"+productId+"']")).getText();
		boolean nameStatus =actName.contains(productName);
		boolean idStatus = actId.contains(productId);
		Assert.assertEquals(nameStatus, true);
		Assert.assertEquals(idStatus, true);
		UtilityClassObject.getTest().log(Status.PASS, "Product Creation Verified");
	}
}
