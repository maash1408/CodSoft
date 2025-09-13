

class BankAccount {
	double balance;
	public BankAccount(double initialBalance) {
		this.balance = initialBalance;
	}

	public double getBalance() {
		// TODO Auto-generated method stub
		return balance;
	}

	public void deposit(double amount) {
		// TODO Auto-generated method stub
		if(amount >0) {
			balance += amount;
			System.out.println("Deposit successful. New balance is: " + balance);
		} else {
			System.out.println("Invalid deposit amount. Please enter a positive number.");
		}
	}

	public boolean withdraw(double amount) {
		if(amount > 0 && amount <= balance) {
			balance -= amount;
			System.out.println("Withdrawal successful. New balance is :  " + balance);
			return true;
		} else if (amount > balance) {
			System.out.println("Insufficient balance. Withdrawal failed.");
			return false;
		} else {
			System.out.println("Invalid withdrawal amount. Please enter a positive number.");
			return false;
		}
		// TODO Auto-generated method stub
		
	}


}
