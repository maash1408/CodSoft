

import java.util.Scanner;

public class ATM {
	private BankAccount account;
	 public ATM(BankAccount account) {
		 this.account = account;
	 }
	 
	 public void displayMenu() {
		 System.out.println("\n Welcome to the ATM..!!");
		 System.out.println("1. Check Balance");
		 System.out.println("2. Deposit");
		 System.out.println("3. Withdraw");
		 System.out.println("4. Exit");
	 }
	 
	 public void run() {
		 Scanner sc = new Scanner(System.in);
		 boolean exit = false;
		 
		 while(!exit) {
			 displayMenu();
			 System.out.print("Choose an option : ");
			 int choice = sc.nextInt();
			 
			 switch(choice) {
			 case 1:
				 checkBalance();
				 break;
			 case 2:
				 System.out.println("Enter amount to deposit :  ");
				 double depositAmount = sc.nextDouble();
				 deposit(depositAmount);
				 break;
			 case 3:
				 System.out.print("Enter amount to withdraw:  ");
				 double withdrawAmount = sc.nextDouble();
				 withdraw(withdrawAmount);
				 break;
			 case 4:
				 exit = true;
				 System.out.print("Thank You for using the ATM..!!");
				 break;
			default:
				 System.out.println("Invalid choice. Please try again.");
			 }
		 }
		 sc.close();
	 }
	 
	 public void checkBalance() {
		 System.out.println("Your current balance is :  " + account.getBalance());
	 }
	 
	 public void deposit(double amount) {
		 account.deposit(amount);
	 }
	 
	 public void withdraw(double amount) {
		 account.withdraw(amount);
	 }
	 public static void main(String[] args) {
		 BankAccount userAccount = new BankAccount(100.00);
		 ATM atm = new ATM(userAccount);
		 atm.run();
	 }
}
