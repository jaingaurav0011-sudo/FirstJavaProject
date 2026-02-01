package conditionalStatement;

import java.util.Scanner;

public class ATMMain {

	public static void main(String[] args) {

		Account gauravAccount = new Account();

		Scanner sc = new Scanner(System.in);

		gauravAccount.balanceAmount = 7850.45;
		gauravAccount.overdraftAmount = 10000;
		gauravAccount.pinNumber = 1234;

		System.out.println("Enter the PIN number");
		gauravAccount.enteredPin = sc.nextInt();

		System.out.println("Enter the amount to withdraw");
		gauravAccount.withdrawAmount = sc.nextInt();

		gauravAccount.validatePinAndWithdrawCash();

//		gauravAccount.atmWithdrawal();

	}

}
