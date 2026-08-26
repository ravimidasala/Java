package com.labpractice;

//import java.util.Scanner;

public class BugTracker {

	private int bugId;
	private String applicationName;
	private String bugtitle;
	private String severity;
	private int priority;
	private String status;
	private String assignedDeveloper;

//	private Scanner sc =new Scanner(System.in);
	public static void main(String[] args) {

		BugTracker bt1 = new BugTracker();
		bt1.bugId = 20;
		bt1.applicationName = "Dhurandhar";
		bt1.bugtitle = "Rehman Dekait";
		bt1.severity = "Nation Threat";
		bt1.priority = 1;
		bt1.status = "In-Process";
		bt1.assignToDeveloper(30, "Hamza Ali Mazari");
		bt1.displayBugSummary();
	}

	String getBugTitle() {

		return bugtitle;
	}

	String getseverity() {
		return severity;
	}

	int getPriority() {

		return priority;
	}

	String getstatus() {
		return status;
	}

	int getBugid() {
		return bugId;
	}

	String getApplicationName() {
		return applicationName;
	}

	String getAssignedDeveloper() {
		return assignedDeveloper;
	}

	void updateStatus(String newstatus) {

		status = newstatus;
	}

	void assignToDeveloper(int bugid, String developerName) {

		if (bugId == bugid) {
		   assignedDeveloper = developerName;
			updateStatus("In-Development");
		} else {
			System.out.println("Cannot assign to developer for the bugId: " + bugid);
			 
		}
	}

	void displayBugSummary() {

		System.out.println("----------------------------------");
		System.out.println("BugId : " + getBugid());
		System.out.println("Bug Title : " + getBugTitle());
		System.out.println("Application : " + getApplicationName());
		System.out.println("Severity : " + getseverity());
		System.out.println("Priority : " + getPriority());
		System.out.println("Status : " + getstatus());
		System.out.println("Assigned Developer : " + getAssignedDeveloper());

	}
}
