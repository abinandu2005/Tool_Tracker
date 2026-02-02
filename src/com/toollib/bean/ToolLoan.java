package com.toollib.bean;

public class ToolLoan {
	
	private int loanID;
	private String memberID;
	private String toolName;
	private String toolCategory;
	private java.sql.Date loanDate;
	private java.sql.Date dueDate;
	private java.sql.Date returnDate;
	private String loanStatus;
	private double dailyUsageFee;
	private double lateFeePerDay;
	private double calculatedLateFeeAmount;
	private String remarks;
	
	public int getLoanID() {
		return loanID;
	}
	public void setLoanID(int loanID) {
		this.loanID = loanID;
	}
	public String getMemberID() {
		return memberID;
	}
	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}
	public String getToolName() {
		return toolName;
	}
	public void setToolName(String toolName) {
		this.toolName = toolName;
	}
	public String getToolCategory() {
		return toolCategory;
	}
	public void setToolCategory(String toolCategory) {
		this.toolCategory = toolCategory;
	}
	public java.sql.Date getLoanDate() {
		return loanDate;
	}
	public void setLoanDate(java.sql.Date loanDate) {
		this.loanDate = loanDate;
	}
	public java.sql.Date getDueDate() {
		return dueDate;
	}
	public void setDueDate(java.sql.Date dueDate) {
		this.dueDate = dueDate;
	}
	public java.sql.Date getReturnDate() {
		return returnDate;
	}
	public void setReturnDate(java.sql.Date returnDate) {
		this.returnDate = returnDate;
	}
	public String getLoanStatus() {
		return loanStatus;
	}
	public void setLoanStatus(String loanStatus) {
		this.loanStatus = loanStatus;
	}
	public double getDailyUsageFee() {
		return dailyUsageFee;
	}
	public void setDailyUsageFee(double dailyUsageFee) {
		this.dailyUsageFee = dailyUsageFee;
	}
	public double getLateFeePerDay() {
		return lateFeePerDay;
	}
	public void setLateFeePerDay(double lateFeePerDay) {
		this.lateFeePerDay = lateFeePerDay;
	}
	public double getCalculatedLateFeeAmount() {
		return calculatedLateFeeAmount;
	}
	public void setCalculatedLateFeeAmount(double calculatedLateFeeAmount) {
		this.calculatedLateFeeAmount = calculatedLateFeeAmount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	
}


