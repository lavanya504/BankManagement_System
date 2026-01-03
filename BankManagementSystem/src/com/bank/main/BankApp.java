package com.bank.main;

import java.util.Scanner;

import com.bank.service.BankService;

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankService bank = new BankService();
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("\n.. Bank Menu ---");
			System.out.println("1. Create Account");
			System.out.println("2. Deposit");
			System.out.println("3. Withdraw");
			System.out.println("4. Check balance");
			System.out.println("5. Exit");
			
			System.out.println("Enter choice:");
			int choice = sc.nextInt();
			
			switch(choice)
			{
			case 1:
				System.out.println("Enter Account Number");
				int accNo = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter name");
				String name = sc.next();
				sc.nextLine();
				System.out.println("Enter initial balance:");
				double bal = sc.nextDouble();
				bank.createAccount(accNo, name, bal);
				break;
				
			case 2:
				System.out.println("Enter Account Number: ");
				int depAcc = sc.nextInt();
				System.out.println("Enter Amount:");
				double depAmt = sc.nextDouble();
				bank.deposit(depAcc, depAmt);
				break;
				
			case 3:
				System.out.println("Enter Account number: ");
				int withAcc = sc.nextInt();
				System.out.println("Enter Amount:");
				double withAmt = sc.nextDouble();
				bank.withdraw(withAcc, withAmt);
				break;
			
			case 4:
				System.out.println("Enter Account Number: ");
				bank.checkBalance(sc.nextInt());
                break;
               
			case 5:
				System.out.println("Thank you for using Bank System");
				sc.close();
				return;
				
				default:
					System.out.println("invalid choice");
			}
		}

	}

}
