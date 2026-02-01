package discount;

import java.util.Scanner;

public class FinalDiscountMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		FinalPrice SalesPrice = new FinalPrice ();
		
		System.out.println("Enter the product price ");
		SalesPrice.markedPrice = sc.nextDouble();
		
		System.out.println("Enter promo code ");
		SalesPrice.promoCode = sc.next();
		
		SalesPrice.discountedPrice();
		
	}

}
