package com.toollib.bean;


public class Member {
	
	private String memberID;
	private String memberName;
	private String flatOrHouseNo;
	private String blockOrTower;
	private String contactNumber;
	private String email;
	private int maxConcurrentLoans;
	private double securityDepositAmount;
	private double outstandingFineAmount;
	private String membershipStatus;
	private java.sql.Date joinedDate;
	private java.sql.Date deactivatedDate;
	private String deactivatedReason;
	
	public String getMemberID() {
		return memberID;
	}
	public void setMemberID(String memberID) {
		this.memberID = memberID;
	}
	public String getMemberName() {
		return memberName;
	}
	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	public String getFlatOrHouseNo() {
		return flatOrHouseNo;
	}
	public void setFlatOrHouseNo(String flatOrHouseNo) {
		this.flatOrHouseNo = flatOrHouseNo;
	}
	public String getBlockOrTower() {
		return blockOrTower;
	}
	public void setBlockOrTower(String blockOrTower) {
		this.blockOrTower = blockOrTower;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getMaxConcurrentLoans() {
		return maxConcurrentLoans;
	}
	public void setMaxConcurrentLoans(int maxConcurrentLoans) {
		this.maxConcurrentLoans = maxConcurrentLoans;
	}
	public double getSecurityDepositAmount() {
		return securityDepositAmount;
	}
	public void setSecurityDepositAmount(double securityDepositAmount) {
		this.securityDepositAmount = securityDepositAmount;
	}
	public double getOutstandingFineAmount() {
		return outstandingFineAmount;
	}
	public void setOutstandingFineAmount(double outstandingFineAmount) {
		this.outstandingFineAmount = outstandingFineAmount;
	}
	public String getMembershipStatus() {
		return membershipStatus;
	}
	public void setMembershipStatus(String membershipStatus) {
		this.membershipStatus = membershipStatus;
	}
	public java.sql.Date getJoinedDate() {
		return joinedDate;
	}
	public void setJoinedDate(java.sql.Date joinedDate) {
		this.joinedDate = joinedDate;
	}
	public java.sql.Date getDeactivatedDate() {
		return deactivatedDate;
	}
	public void setDeactivatedDate(java.sql.Date deactivatedDate) {
		this.deactivatedDate = deactivatedDate;
	}
	public String getDeactivatedReason() {
		return deactivatedReason;
	}
	public void setDeactivatedReason(String deactivatedReason) {
		this.deactivatedReason = deactivatedReason;
	}


}


