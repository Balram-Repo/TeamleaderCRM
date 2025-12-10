package com.ft.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectsPage {

	public ProjectsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add task']/parent::button")
	private WebElement addTaskBtn;
	
	@FindBy(xpath = "//input[@placeholder='Add line title...']")
	private WebElement taskNameEdt;
	
	@FindBy(xpath = "//div[@class='projects_d8TR0 projects_WY2rt projects_FKZbE']")
	private WebElement taskAssignBtn;

	public WebElement getAddTaskBtn() {
		return addTaskBtn;
	}

	public WebElement getTaskNameEdt() {
		return taskNameEdt;
	}

	public WebElement getTaskAssignBtn() {
		return taskAssignBtn;
	}
	
	
}
