package discount;

import java.util.Scanner;

public class FinalDiscountMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		FinalPrice SalesPrice = new FinalPrice();

		System.out.println("Enter the product price ");
		SalesPrice.markedPrice = sc.nextDouble();

		if (SalesPrice.markedPrice >= 1000000) {
			System.out.println("Enter correct product price");
		} else if (SalesPrice.markedPrice >= 0.10) {
			System.out.println("Enter promo code ");

			SalesPrice.promoCode = sc.next();

			SalesPrice.discountedPrice();

		} else {
			System.out.println("Enter correct product price");

		}

	}
}