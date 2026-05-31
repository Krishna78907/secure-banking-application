package com.control;

public class Customer {
	private	String accountHolderName;
	private String account_no;
	private int pin;
	private double balance;
	public String getAccountHolderName() {
		return this.accountHolderName;
	}
	public boolean setAccountHolderName(String accountHolderName) {
		if(accountHolderName!=null && accountHolderName.matches("^[A-Z][a-z]*( [A-Z][a-z]*)*$")) {
		this.accountHolderName = accountHolderName;
		return true;
		} else {
			System.out.println("Invalid! Wrong input");
			this.accountHolderName="INVALID_NAME";
			return false;
		}
		
	}
	public String getAccount_no() {
		return this.account_no;
	}
	public boolean setAccount_no(String account_no) {
		if(account_no !=null && account_no.matches("^\\d+$")) {
		this.account_no = account_no;
		return true;
		} else {
			System.out.println("Invalid! Account number must be numeric digit only");
			this.account_no="INVALID_ACCOUNT NO!";
			return false;
		}
		
	}
	public int getPin() {
		
		return this.pin;
	}
	public boolean setPin(int pin) {
		if(pin>999 && pin<10000) {
		this.pin = pin;
		return true;
		} else {
			System.out.println("Invalid! Enter 4 digit number");
			this.pin=1111;
			return false;
		}
		
	}
	public double getBalance() {
		return this.balance;
	}
	public boolean setBalance(double balance) {
		if(balance>0) {
			this.balance=balance;
			return true;
			} else {
				System.out.println("invalid! must be positive");
				return false;
			}
	}
	

}
