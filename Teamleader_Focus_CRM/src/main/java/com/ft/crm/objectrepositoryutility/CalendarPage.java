package com.ft.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CalendarPage {

	public CalendarPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@href='meetings.php']")
	private WebElement meetingsLink;
	
	@FindBy(xpath = "//a[@href='tasks.php']")
	private WebElement tasksLink;
	
	@FindBy(xpath = "//a[@title='Tasks overview']")
	private WebElement taskOverviewLink;
	
	@FindBy(id = "title")
	private WebElement meetingTitleEdt;
	
	@FindBy(id = "thebutton")
	private WebElement saveBtn;
	
	@FindBy(xpath = "//span[text()='Add meeting']/parent::button")
	private WebElement addMeetingBtn;
	
	@FindBy(xpath = "//h5[@class='ahoy-heading5']")
	private WebElement titleInfo;
	
	@FindBy(xpath = "//span[text()='Mark as done']/parent::button")
	private WebElement taskMarkAsDone;
	
	@FindBy(xpath = "//button[contains(text(),'Skip')]")
	private WebElement skipBtn;
	
	@FindBy(xpath = "//span[text()='Done']")
	private WebElement taskDoneMsg;

	@FindBy(xpath = "//span[@class='d8TR0 ZKEc8 Mndj7 hi46N w3tyf wtZKQ gC9J1']")
	private WebElement taskAssignedDD;
	
	@FindBy(xpath = "//p[text()='Unassigned  ']/ancestor::button")
	private WebElement unassignTaskBtn;
	
	public WebElement getMeetingsLink() {
		return meetingsLink;
	}

	public WebElement getMeetingTitleEdt() {
		return meetingTitleEdt;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getTitleInfo() {
		return titleInfo;
	}

	public WebElement getAddMeetingBtn() {
		return addMeetingBtn;
	}

	public WebElement getTasksLink() {
		return tasksLink;
	}

	public WebElement getTaskMarkAsDone() {
		return taskMarkAsDone;
	}

	public WebElement getSkipBtn() {
		return skipBtn;
	}

	public WebElement getTaskDoneMsg() {
		return taskDoneMsg;
	}

	public WebElement getTaskOverviewLink() {
		return taskOverviewLink;
	}

	public WebElement getTaskAssignedDD() {
		return taskAssignedDD;
	}

	public WebElement getUnassignTaskBtn() {
		return unassignTaskBtn;
	}
	
	
	
}
