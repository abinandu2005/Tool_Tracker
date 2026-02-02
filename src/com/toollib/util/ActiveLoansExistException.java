package com.toollib.util;

public class ActiveLoansExistException extends Exception{
	private static final long serialVersionUID = 1L;
	@Override
	public String toString() {
		return "Active Loans Exist!!!";
	}
}
