package com.ft.crm.endtoendtest;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.ft.crm.baseutility.BaseClass;
import com.ft.crm.generic.webdriverutility.UtilityClassObject;
import com.ft.crm.objectrepositoryutility.CalendarPage;
import com.ft.crm.objectrepositoryutility.CompaniesPage;
import com.ft.crm.objectrepositoryutility.HomePage;
import com.ft.crm.objectrepositoryutility.ProjectsPage;

@Listeners(com.ft.crm.generic.listenters.ListenersImpl.class)
public class ST_AssignTasksToProjectsTest extends BaseClass{

	@Test
	public void assignTasksToCompanyProjectsTest() throws Exception {
		UtilityClassObject.getTest().log(Status.INFO, "Retrieving Data From Excel File");
		String companyName = eUtil.getDataFromExcelFile("Companies", 1, 0) + jUtil.getRandomNumber();
		String task1 = eUtil.getDataFromExcelFile("Projects", 1, 0);
		String task2 = eUtil.getDataFromExcelFile("Projects", 2, 0);
		String task3 = eUtil.getDataFromExcelFile("Projects", 3, 0);

		UtilityClassObject.getTest().log(Status.INFO, "Navigation to Home Page");
		HomePage hp = new HomePage(driver);

		UtilityClassObject.getTest().log(Status.INFO, "Creating Company");
		wUtil.waitForElementToBeClickable(driver, hp.getCompaniesLink()).click();
		CompaniesPage comp = new CompaniesPage(driver);
		wUtil.waitForElementToBeClickable(driver, comp.getAddCompanyBtn()).click();
		wUtil.waitForElementToBeClickable(driver, comp.getCompanyNameEdt()).sendKeys(companyName);
		comp.getSaveBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Add Project to Company");
		wUtil.waitForVisibilityOfElement(driver, comp.getProjectsWidget()).click();
		wUtil.waitForElementToBeClickable(driver, comp.getAddProjectIcon()).click();
		wUtil.waitForVisibilityOfElement(driver, comp.getAddProjectBtn()).click();

		UtilityClassObject.getTest().log(Status.INFO, "Adding Tasks to Project");
		ProjectsPage pp = new ProjectsPage(driver);
		wUtil.waitForVisibilityOfElement(driver, pp.getAddTaskBtn()).click();
		pp.getTaskNameEdt().sendKeys(task1, Keys.ENTER);

		pp.getAddTaskBtn().click();
		pp.getTaskNameEdt().sendKeys(task2, Keys.ENTER);

		pp.getAddTaskBtn().click();
		pp.getTaskNameEdt().sendKeys(task3, Keys.ENTER);

		UtilityClassObject.getTest().log(Status.INFO, "Varifying Tasks in Calendar");
		hp.getCalenderLink().click();
		CalendarPage cp = new CalendarPage(driver);
		wUtil.waitForVisibilityOfElement(driver, cp.getTasksLink()).click();
		wUtil.waitForVisibilityOfElement(driver, cp.getTaskAssignedDD()).click();
		cp.getUnassignTaskBtn().click();
		driver.findElement(By.xpath("//div[text()='" + task1 + "']")).click();
		wUtil.waitForElementToBeClickable(driver, cp.getTaskMarkAsDone()).click();
		wUtil.waitForVisibilityOfElement(driver, cp.getSkipBtn()).click();

		String taskDoneMsg1 = wUtil.waitForVisibilityOfElement(driver, cp.getTaskDoneMsg()).getText();
		Assert.assertEquals(taskDoneMsg1, "Done");
		UtilityClassObject.getTest().log(Status.PASS, "Assigned Task Marked as Done Sussessfully");

		cp.getTaskOverviewLink().click();

		driver.findElement(By.xpath("//div[text()='" + task2 + "']")).click();
		wUtil.waitForElementToBeClickable(driver, cp.getTaskMarkAsDone()).click();
		wUtil.waitForVisibilityOfElement(driver, cp.getSkipBtn()).click();

		String taskDoneMsg2 = wUtil.waitForVisibilityOfElement(driver, cp.getTaskDoneMsg()).getText();
		Assert.assertEquals(taskDoneMsg2, "Done");
		UtilityClassObject.getTest().log(Status.PASS, "Assigned Task Marked as Done Sussessfully");

		cp.getTaskOverviewLink().click();

		driver.findElement(By.xpath("//div[text()='" + task3 + "']")).click();
		wUtil.waitForElementToBeClickable(driver, cp.getTaskMarkAsDone()).click();
		wUtil.waitForVisibilityOfElement(driver, cp.getSkipBtn()).click();

		String taskDoneMsg3 = wUtil.waitForVisibilityOfElement(driver, cp.getTaskDoneMsg()).getText();
		Assert.assertEquals(taskDoneMsg3, "Done");
		UtilityClassObject.getTest().log(Status.PASS, "Assigned Task Marked as Done Sussessfully");

	}
}
