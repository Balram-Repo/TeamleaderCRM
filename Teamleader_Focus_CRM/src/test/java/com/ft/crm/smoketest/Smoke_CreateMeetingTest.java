package com.ft.crm.smoketest;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ft.crm.baseutility.BaseClass;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.objectrepositoryutility.CalendarPage;
import com.ft.crm.objectrepositoryutility.HomePage;

@Listeners(com.ft.crm.generic.listenters.ListenersImpl.class)
public class Smoke_CreateMeetingTest extends BaseClass {
	
	@Test
	public void createMeetingTest() throws Exception {
		UtilityClassObject.getTest().log(Status.INFO, "Reading Data From Excel File");
		String title = eUtil.getDataFromExcelFile("Meeting", 1, 0);
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Home Page");
		HomePage hp = new HomePage(driver);
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Calendar Page");
		wUtil.waitForElementToBeClickable(driver, hp.getCalenderLink()).click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigating to Meetings Page");
		CalendarPage cp = new CalendarPage(driver);
		cp.getMeetingsLink().click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Creating new Meeting");
		wUtil.waitForElementToBeClickable(driver, cp.getAddMeetingBtn()).click();
		wUtil.waitForVisibilityOfElement(driver, cp.getMeetingTitleEdt()).sendKeys(title);
		cp.getSaveBtn().click();
		
		String actTitle = wUtil.waitForVisibilityOfElement(driver, cp.getTitleInfo()).getText();
		boolean titleStatus = actTitle.contains(title);
		Assert.assertEquals(titleStatus, true);
		
	}
}
