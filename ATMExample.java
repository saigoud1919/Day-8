package com.codegnan.controlstatements;

import java.util.Scanner;

public class ATMExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		double balance=50000;
		int pin=1234;
		int enteredPin;
		System.out.println("Enter Your Pin..");
		enteredPin = scanner.nextInt();
		if(enteredPin !=pin ) {
			System.out.println("Incorrect pin.Existing..");
			return;
			
		}
		int choice ;
		do {
		System.out.println("||==========||");
		System.out.println("||====ATM Menu=====||");
		System.out.println("||====1.Check Balance====||");
		System.out.println("||====2.Deposit====||");
		System.out.println("||====3.Withdraw====||");
		System.out.println("||====4.Exit====||");
		System.out.println("||========||");
		System.out.println("Enter Your Choice");
		choice=scanner.nextInt();
	
		switch(choice) {
		case 1:
			System.out.println("Your Balance is : "+balance);
			break;
		case 2:
			System.out.println("Enter Deposit Amount : ");
			double depositAmount=scanner.nextDouble();
			if(depositAmount%100!=0) {
				System.out.println("Please Deposit Multiples of 100 like " + "[700,1000,1500]");
			}else {
				if(depositAmount<500) {
					System.out.println("Please Deposit Minimum 500 rupees");
				}else {
					balance+=depositAmount;
					System.out.println("Deposited: " + depositAmount+"successfully...updated balance is : " + balance);
				}
			}
			break;
		case 3:
			System.out.println("Enter Withdraw Amount ");
			double withdraw=scanner.nextDouble();
			if(withdraw %100!=0) {
				System.out.println("Please Withdraw Multiples of 100 like " + "[700,1000,1500]");
			}else {
				if(withdraw <500) {
					System.out.println("Please Withdraw Minimum 500 rupees");
				}else {
					balance-=withdraw ;
					System.out.println("Deposited: " + withdraw +"successfully...updated balance is : " + balance);
				}
			
		}
			break;
		case 4:
			System.out.println("Existing.. Thank you for using our  ATM");
			break;
		default:
			System.out.println("Invalid choice" + "Please choose a valid ");
			break;
	}
		}while (choice !=4);
		scanner.close();
}
}
