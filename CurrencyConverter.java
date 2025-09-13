

import java.util.Scanner;

public class CurrencyConverter {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Select base currency: 1. USD 2. EUR 3. INR");
		int baseChoice = sc.nextInt();
		
		System.out.println("Select target currency: 1. USD 2. EUR 3. INR");
		int targetChoice = sc.nextInt();
		
		System.out.print("Enter the amount: ");
		double amount = sc.nextDouble();
		
		double[][] rates = {
				{1.0, 0.93, 83.0},
				{1.08, 1.0, 89.5	},
				{0.012, 0.011, 1.0}
		};
		
		double result = amount * rates[baseChoice-1][targetChoice-1];
		
		String[] symbols = {"$", "€", "₹"};
		System.out.println("Converted amount: " + symbols[targetChoice-1] + result);
		
		sc.close();
	}
}

