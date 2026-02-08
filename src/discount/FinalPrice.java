package discount;

public class FinalPrice {

	double markedPrice;
	String promoCode;
	int discount = 50;

	void discountedPrice() {

		if ("Promo5".equals(promoCode)) {
			discount += 5;
		} else if ("Promo10".equals(promoCode)) {
			discount += 10;
		} else if ("Promo20".equals(promoCode)) {
			discount += 20;
		} else {
			System.out.println("Promo Code is Invalid");
		}

		System.out.println("Total discount is " + discount + "%");
		Double finalDiscountedPrice = markedPrice * (1 - discount / 100.0);
		System.out.println("Discounted product price is " + finalDiscountedPrice);

	}

}
