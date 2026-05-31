package com.control;

import java.util.Scanner;

public class BankApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Customer acc=new Customer();
		System.out.println("New User registration");
		
		System.out.println("Enter account holdername");
		String name=sc.nextLine();
		if(!acc.setAccountHolderName(name)) {
			System.out.println("Invalid input! Registration Cancelled, Please try again");
			sc.close();
			return;
		}
		
		System.out.println("Enter Bank account Number");
		String acc_no=sc.next();
		if(!acc.setAccount_no(acc_no)) {
			System.out.println("Invalid input! Registration Cancelled, Please try again");
			sc.close();
			return;
		}
		
		
		System.out.println("Enter password");
		int password=sc.nextInt();
		if(!acc.setPin(password)) {
		System.out.println("Invalid input! Registration Cancelled, Please try again");
		sc.close();
		return;
		}
		
		
		System.out.println("Enter Amount");
		int amount=sc.nextInt();
		if(!acc.setBalance(amount)) {
			System.out.println("Invalid input! Registration Cancelled, Please try again");
		sc.close();
		return;
		}
		
		System.out.println("-----Customer Details-----");
		System.out.printf("Customer Name: "+acc.getAccountHolderName()+"\n Account Number: 0"+acc.getAccount_no()+"\n Account Password is: "+acc.getPin()+"\n Avilable balance is: "+acc.getBalance());
sc.close();
	}

}
